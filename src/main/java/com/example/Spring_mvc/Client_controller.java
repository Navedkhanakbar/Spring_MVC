package com.example.Spring_mvc;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@SessionAttributes("client")
public class Client_controller {


    // step1: preparing client object before any from loads;
    @ModelAttribute("client")
    public Client setUpClientform() {
        return new Client();
    }


    //step2: show the first from;
    @GetMapping("/step1")
    public String Showstep1() {
        return "step1";
    }


    //step3: processing step1 and moving to second step;
    @PostMapping("/step1")
    public String Proccessstep1(@ModelAttribute("client") Client client) {
        // client is automatically stored in session;
        return "step2";
    }

    // step4 process final submission
    @PostMapping("step2")
    public String proccessstep2(@ModelAttribute("client") Client client, Model model) {
        // this client is the same form the step1(data presented in session)
        model.addAttribute("message","registration completed for " + client.getName());
        return "result";
    }


    @PostMapping("/complete")
    public String complete(@ModelAttribute("user") User user, SessionStatus status) {
        status.setComplete(); // removes 'user' from session
        return "done";
    }


}
