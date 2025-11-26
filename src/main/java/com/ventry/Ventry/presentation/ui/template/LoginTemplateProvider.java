package com.ventry.Ventry.presentation.ui.template;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;

@Controller
@RequestMapping("/login")
public class LoginTemplateProvider {

    @GetMapping
    public String loginDetails(Model model){
        return "login/login-form";
    }
}
