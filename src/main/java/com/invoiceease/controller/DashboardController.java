package com.invoiceease.controller;

import com.invoiceease.dao.AppDao;
import com.invoiceease.model.Customer;
import com.invoiceease.model.Invoice;
import com.invoiceease.model.User;
import jakarta.servlet.http.HttpSession;
import java.math.BigDecimal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private AppDao dao;

    @GetMapping("/dashboard")
    public String show(HttpSession session, Model model) {
        Object userId = session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }

        Long currentUserId = ((Number) userId).longValue();
        var customers = dao.list(
                "select c from Customer c where c.user.id=?1",
                Customer.class,
                currentUserId
        );
        var invoices = dao.list(
                "select i from Invoice i where i.user.id=?1 order by i.id desc",
                Invoice.class,
                currentUserId
        );

        model.addAttribute("user", dao.find(User.class, currentUserId));
        model.addAttribute("customerCount", customers.size());
        model.addAttribute("invoiceCount", invoices.size());
        model.addAttribute(
                "outstanding",
                invoices.stream()
                        .map(Invoice::getBalance)
                        .reduce(BigDecimal.ZERO, BigDecimal::add)
        );
        model.addAttribute("recent", invoices);

        return "dashboard";
    }
}