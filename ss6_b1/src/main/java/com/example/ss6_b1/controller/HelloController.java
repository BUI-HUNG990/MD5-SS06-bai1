package com.example.ss6_b1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.example.ss6_b1.dao.StudentDAO;

import java.util.List;

@Controller
@RequestMapping(value = {"/","/hello"})
public class HelloController {
    @Autowired
    private StudentDAO studentDAO;

    @GetMapping
    public String hello(Model model) {
        model.addAttribute("message", "Chào mừng đến với ứng dụng của chúng tôi!");

        List<String> listString = studentDAO.getListString();
        model.addAttribute("listString", listString);

        return "hello";
    }
}