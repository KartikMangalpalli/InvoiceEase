package com.invoiceease.service;

import com.invoiceease.dao.AppDao;
import com.invoiceease.model.Customer;
import com.invoiceease.model.Invoice;
import com.invoiceease.model.InvoiceItem;
import com.invoiceease.model.Payment;
import com.invoiceease.model.User;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class InvoiceService {

    private final AppDao dao;

    public InvoiceService(AppDao dao) {
        this.dao = dao;
    }

    public Invoice create(
            User user,
            Long customerId,
            String[] descriptions,
            String[] quantities,
            String[] prices,
            String gst,
            String dueDate,
            String notes) {

        Customer customer = dao.find(Customer.class, customerId);

        if (customer == null || !customer.getUser().getId().equals(user.getId())) {
            throw new IllegalArgumentException("Choose a valid customer.");
        }

        if (descriptions == null
                || quantities == null
                || prices == null
                || descriptions.length == 0
                || descriptions.length != quantities.length
                || descriptions.length != prices.length) {
            throw new IllegalArgumentException("Add valid invoice items.");
        }

        Invoice invoice = new Invoice();
        invoice.setUser(user);
        invoice.setCustomer(customer);
        invoice.setIssueDate(LocalDate.now());
        invoice.setDueDate(
                dueDate == null || dueDate.isBlank() ? null : LocalDate.parse(dueDate)
        );
        invoice.setInvoiceNumber(
                "INV-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase()
        );
        invoice.setGstPercent(
                new BigDecimal(gst == null || gst.isBlank() ? "0" : gst)
        );
        invoice.setNotes(notes);

        BigDecimal subtotal = BigDecimal.ZERO;

        for (int index = 0; index < descriptions.length; index++) {
            if (descriptions[index].isBlank()) {
                continue;
            }

            BigDecimal quantity = new BigDecimal(quantities[index]);
            BigDecimal unitPrice = new BigDecimal(prices[index]);

            if (quantity.signum() <= 0 || unitPrice.signum() < 0) {
                throw new IllegalArgumentException(
                        "Quantity must be positive and price non-negative."
                );
            }

            InvoiceItem item = new InvoiceItem();
            item.setInvoice(invoice);
            item.setDescription(descriptions[index].trim());
            item.setQuantity(quantity);
            item.setUnitPrice(unitPrice);
            item.setLineTotal(
                    quantity.multiply(unitPrice).setScale(2, RoundingMode.HALF_UP)
            );

            invoice.getItems().add(item);
            subtotal = subtotal.add(item.getLineTotal());
        }

        if (invoice.getItems().isEmpty()
                || invoice.getGstPercent().signum() < 0
                || invoice.getGstPercent().compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException(
                    "GST must be between 0 and 100 and at least one item is required."
            );
        }

        BigDecimal gstAmount = subtotal
                .multiply(invoice.getGstPercent())
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);

        invoice.setSubtotal(subtotal);
        invoice.setGstAmount(gstAmount);
        invoice.setTotal(subtotal.add(gstAmount));
        invoice.setStatus("UNPAID");

        return dao.save(invoice);
    }

    public void payment(
            User user,
            Long invoiceId,
            String amount,
            String method,
            String date,
            String reference) {

        Invoice invoice = dao.find(Invoice.class, invoiceId);

        if (invoice == null || !invoice.getUser().getId().equals(user.getId())) {
            throw new IllegalArgumentException("Invoice not found.");
        }

        BigDecimal paymentAmount = new BigDecimal(amount);

        if (paymentAmount.signum() <= 0
                || paymentAmount.compareTo(invoice.getBalance()) > 0) {
            throw new IllegalArgumentException(
                    "Payment must be positive and cannot exceed the balance."
            );
        }

        Payment payment = new Payment();
        payment.setInvoice(invoice);
        payment.setAmount(paymentAmount);
        payment.setMethod(method);
        payment.setPaymentDate(
                date == null || date.isBlank() ? LocalDate.now() : LocalDate.parse(date)
        );
        payment.setReference(reference);

        invoice.getPayments().add(payment);
        invoice.setStatus(
                invoice.getPaidAmount().compareTo(invoice.getTotal()) >= 0
                        ? "PAID"
                        : "PARTIALLY_PAID"
        );

        dao.save(invoice);
    }
}