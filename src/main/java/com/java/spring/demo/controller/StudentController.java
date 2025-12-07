package com.java.spring.demo.controller;

import com.java.spring.demo.domain.Student;
import com.java.spring.demo.domain.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/students")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("students", service.findAll());
        return "students/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("student", new Student());
        return "students/form";
    }

    @PostMapping
    public String create(@ModelAttribute Student student) {
        service.save(student);
        return "redirect:/students";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable("id") Long id, Model model) {
        service.findById(id).ifPresentOrElse(
                s -> model.addAttribute("student", s),
                () -> model.addAttribute("student", new Student())
        );
        return "students/form";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Student student) {
        service.save(student);
        return "redirect:/students";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        service.deleteById(id);
        return "redirect:/students";
    }

    // New dashboard endpoint - groups students by address
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        List<Student> students = service.findAll();
        Map<String, List<Student>> grouped = students.stream()
                .collect(Collectors.groupingBy(s -> {
                    String addr = s.getAddress();
                    return (addr == null || addr.trim().isEmpty()) ? "(No address)" : addr.trim();
                }, LinkedHashMap::new, Collectors.toList()));

        // Also prepare counts per address
        Map<String, Integer> counts = new LinkedHashMap<>();
        grouped.forEach((k, v) -> counts.put(k, v.size()));

        model.addAttribute("grouped", grouped);
        model.addAttribute("counts", counts);
        model.addAttribute("total", students.size());
        return "students/dashboard";
    }
}
