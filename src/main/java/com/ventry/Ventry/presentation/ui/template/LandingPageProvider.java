package com.ventry.Ventry.presentation.ui.template;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ventry.Ventry.application.serviceImplementation.EventServiceImpl;

@Controller
@RequestMapping("/home")
public class LandingPageProvider {

    private final EventServiceImpl eventServiceImpl;

    public LandingPageProvider(EventServiceImpl eventServiceImpl) {
        this.eventServiceImpl = eventServiceImpl;
    }

    @GetMapping("")
    public String listEventsName(Model model) {
        model.addAttribute("events", eventServiceImpl.findAll());
        return "index";
    }
}
