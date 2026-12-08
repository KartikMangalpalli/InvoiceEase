package com.invoiceease.service;
import com.invoiceease.dao.AppDao;import com.invoiceease.model.*;import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;import java.math.*;import java.time.*;import java.util.UUID;
@Service @Transactional public class InvoiceService {
 private final AppDao dao;public InvoiceService(AppDao d){dao=d;}
 public Invoice create(User u,Long cid,String[] desc,String[] qty,String[] price,String gst,String due,String notes){
  Customer c=dao.find(Customer.class,cid);if(c==null||!c.getUser().getId().equals(u.getId()))throw new IllegalArgumentException("Choose a valid customer.");
  if(desc==null||qty==null||price==null||desc.length==0||desc.length!=qty.length||desc.length!=price.length)throw new IllegalArgumentException("Add valid invoice items.");
  Invoice i=new Invoice();i.setUser(u);i.setCustomer(c);i.setIssueDate(LocalDate.now());i.setDueDate(due==null||due.isBlank()?null:LocalDate.parse(due));i.setInvoiceNumber("INV-"+UUID.randomUUID().toString().substring(0,8).toUpperCase());i.setGstPercent(new BigDecimal(gst==null||gst.isBlank()?"0":gst));i.setNotes(notes);
  BigDecimal sub=BigDecimal.ZERO;
  for(int n=0;n<desc.length;n++){if(desc[n].isBlank())continue;BigDecimal q=new BigDecimal(qty[n]),p=new BigDecimal(price[n]);if(q.signum()<=0||p.signum()<0)throw new IllegalArgumentException("Quantity must be positive and price non-negative.");InvoiceItem x=new InvoiceItem();x.setInvoice(i);x.setDescription(desc[n].trim());x.setQuantity(q);x.setUnitPrice(p);x.setLineTotal(q.multiply(p).setScale(2,RoundingMode.HALF_UP));i.getItems().add(x);sub=sub.add(x.getLineTotal());}
  if(i.getItems().isEmpty()||i.getGstPercent().signum()<0||i.getGstPercent().compareTo(new BigDecimal("100"))>0)throw new IllegalArgumentException("GST must be between 0 and 100 and at least one item is required.");
  i.setSubtotal(sub);i.setGstAmount(sub.multiply(i.getGstPercent()).divide(new BigDecimal("100"),2,RoundingMode.HALF_UP));i.setTotal(sub.add(i.getGstAmount()));i.setStatus("UNPAID");return dao.save(i);
 }
 public void payment(User u,Long id,String amount,String method,String date,String ref){
  Invoice i=dao.find(Invoice.class,id);if(i==null||!i.getUser().getId().equals(u.getId()))throw new IllegalArgumentException("Invoice not found.");
  BigDecimal a=new BigDecimal(amount);if(a.signum()<=0||a.compareTo(i.getBalance())>0)throw new IllegalArgumentException("Payment must be positive and cannot exceed the balance.");
  Payment p=new Payment();p.setInvoice(i);p.setAmount(a);p.setMethod(method);p.setPaymentDate(date==null||date.isBlank()?LocalDate.now():LocalDate.parse(date));p.setReference(ref);i.getPayments().add(p);
  i.setStatus(i.getPaidAmount().compareTo(i.getTotal())>=0?"PAID":"PARTIALLY_PAID");dao.save(i);
 }
}