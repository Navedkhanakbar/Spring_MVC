package com.example.Spring_mvc;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping
public class User_Controller {


    @RequestMapping
    public String form(Model model) {
        return "Form";
    }

    @RequestMapping("/register")
    public String register(@ModelAttribute User user,Model model) {
        model.addAttribute("message","Registered user "+user.getName());
        return "Successful";
    }




}
