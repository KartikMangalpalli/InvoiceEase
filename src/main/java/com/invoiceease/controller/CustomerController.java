package com.invoiceease.controller;

import com.invoiceease.dao.AppDao;
import com.invoiceease.model.Customer;
import com.invoiceease.model.User;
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
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private AppDao dao;

    @GetMapping
    public String list(HttpSession session, Model model) {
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
        return "customers";
    }

    @PostMapping("/save")
    public String save(
            @RequestParam("name") String name,
            @RequestParam(value = "email", required = false) String email,
            @RequestParam(value = "phone", required = false) String phone,
            @RequestParam(value = "address", required = false) String address,
            HttpSession session) {
        Object userId = session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }
        if (name.isBlank()) {
            return "redirect:/customers";
        }

        Customer customer = new Customer();
        customer.setUser(dao.find(User.class, userId));
        customer.setName(name.trim());
        customer.setEmail(email);
        customer.setPhone(phone);
        customer.setAddress(address);
        dao.save(customer);

        return "redirect:/customers";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id, HttpSession session) {
        Object userId = session.getAttribute("userId");
        if (userId == null) {
            return "redirect:/login";
        }

        Customer customer = dao.find(Customer.class, id);
        if (customer != null
                && customer.getUser().getId().equals(((Number) userId).longValue())
                && dao.count(
                        "select count(i) from Invoice i where i.customer.id=?1",
                        id
                ) == 0) {
            dao.remove(customer);
        }
        return "redirect:/customers";
    }
}