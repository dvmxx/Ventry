package com.ventry.Ventry.presentation;

import com.ventry.Ventry.application.service.EventServiceImplementation;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/home")
public class LandingPageProvider {

    private final EventServiceImplementation eventServiceImplementation;

    public LandingPageProvider(EventServiceImplementation eventServiceImplementation) {
        this.eventServiceImplementation = eventServiceImplementation;
    }

    @GetMapping("")
    public String listEventsName(Model model) {
        model.addAttribute("events", eventServiceImplementation.findAll());
        return "index";
    }
}
