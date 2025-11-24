package com.ventry.Ventry.presentation.ui.template;

import com.ventry.Ventry.application.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class LandingPageProvider {

    @Autowired
    EventService eventService;

    @GetMapping()
    public String index(Model model) {
        model.addAttribute("events", eventService.findAll().stream().limit(9).toList());
        return "index";
    }
}
