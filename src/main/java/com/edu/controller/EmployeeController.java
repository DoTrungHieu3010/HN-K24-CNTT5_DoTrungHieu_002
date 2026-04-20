package com.edu.controller;

import com.edu.model.entity.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/employee")
public class EmployeeController {
    @GetMapping("/read")
    public String readEmployee() {
        return "employee-list";
    }

    @PostMapping("/form")
    public String saveEmployee(Employee employee, Model model) {
        model.addAttribute("employee", employee);
        return "employee-form";
    }
}
