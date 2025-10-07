package com.example.Spring_mvc;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class Controller_home {

    @GetMapping("/hello")
    public String sayHello(Model model) {
        model.addAttribute("message","hello this is spring MVC");
        return "home";
    }

    @GetMapping("/greet")
    public String greet_people(@RequestParam String name,Model model) {
        model.addAttribute("message","hello " + name + " mera naam Al_fiya hai");
        return "greet";
    }

}
