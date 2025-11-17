package com.ventry.Ventry.presentation.ui.template;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TemplateProvider {

    @GetMapping("/")
    public String index(Model model) {
        return "redirect:/home";
    }
}

