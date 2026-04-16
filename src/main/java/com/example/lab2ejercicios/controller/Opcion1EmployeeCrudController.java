package com.example.lab2ejercicios.controller;

import com.example.lab2ejercicios.dto.EmployeeForm;
import com.example.lab2ejercicios.entity.Employee;
import com.example.lab2ejercicios.entity.Job;
import com.example.lab2ejercicios.repository.EmployeeRepository;
import com.example.lab2ejercicios.repository.JobRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/opcion1/employee")
public class Opcion1EmployeeCrudController {

    private final EmployeeRepository employeeRepository;
    private final JobRepository jobRepository;

    public Opcion1EmployeeCrudController(EmployeeRepository employeeRepository, JobRepository jobRepository) {
        this.employeeRepository = employeeRepository;
        this.jobRepository = jobRepository;
    }

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("employees", employeeRepository.findAll());
        return "op1-employee-list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("employeeForm", new EmployeeForm());
        model.addAttribute("jobs", jobRepository.findAllByOrderByJobTitleAsc());
        model.addAttribute("mode", "create");
        return "op1-employee-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute EmployeeForm form, Model model) {
        String error = validate(form);
        if (error != null) {
            model.addAttribute("error", error);
            model.addAttribute("jobs", jobRepository.findAllByOrderByJobTitleAsc());
            model.addAttribute("mode", "create");
            return "op1-employee-form";
        }

        Job job = jobRepository.findById(form.getJobId()).orElse(null);
        Employee employee = new Employee();
        employee.setFirstName(form.getFirstName());
        employee.setLastName(form.getLastName());
        employee.setEmail(form.getEmail());
        employee.setPhoneNumber(form.getPhoneNumber());
        employee.setSalary(form.getSalary());
        employee.setHireDate(LocalDateTime.now());
        employee.setJob(job);

        employeeRepository.save(employee);
        return "redirect:/opcion1/employee/list";
    }

    @GetMapping("/edit")
    public String edit(@RequestParam Integer id, Model model) {
        Employee employee = employeeRepository.findById(id).orElse(null);
        if (employee == null) return "redirect:/opcion1/employee/list";

        EmployeeForm form = new EmployeeForm();
        form.setEmployeeId(employee.getEmployeeId());
        form.setFirstName(employee.getFirstName());
        form.setLastName(employee.getLastName());
        form.setEmail(employee.getEmail());
        form.setPhoneNumber(employee.getPhoneNumber());
        form.setSalary(employee.getSalary());
        form.setJobId(employee.getJob() != null ? employee.getJob().getJobId() : null);

        model.addAttribute("employeeForm", form);
        model.addAttribute("jobs", jobRepository.findAllByOrderByJobTitleAsc());
        model.addAttribute("mode", "edit");
        return "op1-employee-form";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute EmployeeForm form, Model model) {
        String error = validate(form);
        if (error != null) {
            model.addAttribute("error", error);
            model.addAttribute("jobs", jobRepository.findAllByOrderByJobTitleAsc());
            model.addAttribute("mode", "edit");
            return "op1-employee-form";
        }

        Employee employee = employeeRepository.findById(form.getEmployeeId()).orElse(null);
        if (employee == null) return "redirect:/opcion1/employee/list";

        Job job = jobRepository.findById(form.getJobId()).orElse(null);
        employee.setFirstName(form.getFirstName());
        employee.setLastName(form.getLastName());
        employee.setEmail(form.getEmail());
        employee.setPhoneNumber(form.getPhoneNumber());
        employee.setSalary(form.getSalary());
        employee.setJob(job);

        employeeRepository.save(employee);
        return "redirect:/opcion1/employee/list";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam Integer id) {
        if (employeeRepository.existsById(id)) {
            employeeRepository.deleteById(id);
        }
        return "redirect:/opcion1/employee/list";
    }

    private String validate(EmployeeForm form) {
        if (form.getLastName() == null || form.getLastName().isBlank()) return "El apellido es obligatorio";
        if (form.getEmail() == null || form.getEmail().isBlank()) return "El email es obligatorio";
        if (form.getJobId() == null || form.getJobId().isBlank()) return "Debes seleccionar un job";
        if (!jobRepository.existsById(form.getJobId())) return "El job no existe";
        return null;
    }
}
