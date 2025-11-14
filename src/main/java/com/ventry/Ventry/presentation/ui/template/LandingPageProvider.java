package com.ventry.Ventry.presentation.ui.template;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ventry.Ventry.presentation.service.EventService;

@Controller
@RequestMapping("/home")
public class LandingPageProvider {

    @Autowired
    EventService eventService;

    @GetMapping("")
    public String listEventsName(Model model) {
        model.addAttribute("events", eventService.findAll());
        return "index";
    }
}
