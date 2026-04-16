package com.example.lab2ejercicios.controller;

import com.example.lab2ejercicios.repository.EmployeeRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

@Controller
@RequestMapping("/opcion2/employee")
public class Opcion2EmployeeQueryController {

    private final EmployeeRepository employeeRepository;

    public Opcion2EmployeeQueryController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @GetMapping("/search-lastname")
    public String searchLastName(@RequestParam(required = false) String lastName, Model model) {
        model.addAttribute("employees",
                (lastName == null || lastName.isBlank()) ? employeeRepository.findAll()
                        : employeeRepository.findByLastName(lastName));
        return "op2-employee-list";
    }

    @GetMapping("/search-text")
    public String searchText(@RequestParam(required = false) String text, Model model) {
        model.addAttribute("employees",
                (text == null || text.isBlank()) ? employeeRepository.findAll()
                        : employeeRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(text, text));
        return "op2-employee-list";
    }

    @GetMapping("/search-salary-greater")
    public String salaryGreater(@RequestParam(required = false) BigDecimal salary, Model model) {
        model.addAttribute("employees",
                salary == null ? employeeRepository.findAll()
                        : employeeRepository.findBySalaryGreaterThan(salary));
        return "op2-employee-list";
    }

    @GetMapping("/search-salary-between")
    public String salaryBetween(@RequestParam(required = false) BigDecimal min,
                                @RequestParam(required = false) BigDecimal max,
                                Model model) {
        if (min == null || max == null) {
            model.addAttribute("employees", employeeRepository.findAll());
        } else {
            model.addAttribute("employees", employeeRepository.findBySalaryBetween(min, max));
        }
        return "op2-employee-list";
    }
}
