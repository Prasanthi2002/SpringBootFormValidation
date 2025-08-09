
package com.example.formvalidation.controller;

import com.example.formvalidation.model.Customer;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cust")
public class CustomerController {

    @GetMapping("/form")
    public String showForm(Model model) {
        model.addAttribute("customer", new Customer());
        return "customerForm";
    }

    @PostMapping("/save.do")
    public String submitForm(@Valid @ModelAttribute("customer") Customer customer,
                             BindingResult result) {
        if (result.hasErrors()) {
            return "customerForm";
        }
        return "success";
    }
}
