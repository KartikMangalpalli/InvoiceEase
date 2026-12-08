package com.invoiceease.controller;

import com.invoiceease.dao.AppDao;
import com.invoiceease.model.Invoice;
import com.invoiceease.model.User;
import com.invoiceease.service.InvoiceService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private AppDao dao;

    private final InvoiceService invoiceService;

    public PaymentController(InvoiceService invoiceService) {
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
        return "payments";
    }

    @PostMapping("/add")
    public String add(
            @RequestParam("invoiceId") Long invoiceId,
            @RequestParam("amount") String amount,
            @RequestParam("method") String method,
            @RequestParam(value = "paymentDate", required = false) String paymentDate,
            @RequestParam(value = "reference", required = false) String reference,
            HttpSession session,
            Model model) {
        Object userId = session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }

        try {
            invoiceService.payment(
                    dao.find(User.class, userId),
                    invoiceId,
                    amount,
                    method,
                    paymentDate,
                    reference
            );
        } catch (Exception exception) {
            model.addAttribute("error", exception.getMessage());
        }

        return list(session, model);
    }
}