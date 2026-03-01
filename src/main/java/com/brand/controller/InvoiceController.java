package com.brand.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.brand.entity.Invoice;
import com.brand.repository.InvoiceRepository;

@Controller
public class InvoiceController {

    @Autowired
    private InvoiceRepository repository;

    @GetMapping("/")
    public String dashboard() {
        return "dashboard";
    }

    @GetMapping("/invoice/create")
    public String createInvoice(Model model) {
        model.addAttribute("invoice", new Invoice());
        return "create-invoice";
    }

    @PostMapping("/invoice/save")
    public String saveInvoice(@ModelAttribute Invoice invoice) {
        invoice.setAmountPayable(invoice.getQty() * invoice.getCostPerQty());
        repository.save(invoice);
        return "redirect:/";
    }
}
