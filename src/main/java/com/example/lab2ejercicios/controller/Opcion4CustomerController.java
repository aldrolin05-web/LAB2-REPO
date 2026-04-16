package com.example.lab2ejercicios.controller;
import com.example.lab2ejercicios.repository.CustomerRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/opcion4/customer")
public class Opcion4CustomerController {
    private final CustomerRepository customerRepository;
    public Opcion4CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping("/country")
    public String searchByCountry(@RequestParam(required = false) String country, Model model) {
        model.addAttribute("customers",
                (country == null || country.isBlank()) ? customerRepository.findAll()
                        : customerRepository.findByCountry(country));
        return "op4-customer-list";
    }

    @GetMapping("/company")
    public String searchByCompany(@RequestParam(required = false) String company, Model model) {
        model.addAttribute("customers",
                (company == null || company.isBlank()) ? customerRepository.findAll()
                        : customerRepository.findByCompanyNameContainingIgnoreCase(company));
        return "op4-customer-list";
    }
}
