package com.invoiceease.controller;

import com.invoiceease.dao.AppDao;
import com.invoiceease.model.Customer;
import com.invoiceease.model.Invoice;
import com.invoiceease.model.User;
import com.invoiceease.service.InvoiceService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/invoices")
public class InvoiceController {

    @Autowired
    private AppDao dao;

    private final InvoiceService invoiceService;

    public InvoiceController(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    @GetMapping
    public String list(HttpSession session, Model model) {
        Object userId = session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }

        model.addAttribute(
                "invoices",
                dao.list(
                        "select i from Invoice i where i.user.id=?1 order by i.id desc",
                        Invoice.class,
                        ((Number) userId).longValue()
                )
        );
        return "invoices";
    }

    @GetMapping("/new")
    public String form(HttpSession session, Model model) {
        Object userId = session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }

        model.addAttribute(
                "customers",
                dao.list(
                        "select c from Customer c where c.user.id=?1 order by c.name",
                        Customer.class,
                        ((Number) userId).longValue()
                )
        );
        return "invoice-form";
    }

    @PostMapping("/save")
    public String save(
            @RequestParam("customerId") Long customerId,
            @RequestParam("description") String[] description,
            @RequestParam("quantity") String[] quantity,
            @RequestParam("unitPrice") String[] unitPrice,
            @RequestParam(value = "gstPercent", defaultValue = "0") String gstPercent,
            @RequestParam(value = "dueDate", required = false) String dueDate,
            @RequestParam(value = "notes", required = false) String notes,
            HttpSession session,
            Model model) {
        Object userId = session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }

        try {
            Invoice invoice = invoiceService.create(
                    dao.find(User.class, userId),
                    customerId,
                    description,
                    quantity,
                    unitPrice,
                    gstPercent,
                    dueDate,
                    notes
            );
            return "redirect:/invoices/view/" + invoice.getId();
        } catch (Exception exception) {
            model.addAttribute("error", exception.getMessage());
            model.addAttribute(
                    "customers",
                    dao.list(
                            "select c from Customer c where c.user.id=?1",
                            Customer.class,
                            ((Number) userId).longValue()
                    )
            );
            return "invoice-form";
        }
    }

    @GetMapping("/view/{id}")
    public String view(
            @PathVariable("id") Long id,
            HttpSession session,
            Model model) {
        Object userId = session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }

        Invoice invoice = dao.find(Invoice.class, id);
        if (invoice == null
                || !invoice.getUser().getId().equals(((Number) userId).longValue())) {
            return "redirect:/invoices";
        }

        model.addAttribute("invoice", invoice);
        return "invoice-view";
    }
}