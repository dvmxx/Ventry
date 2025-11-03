package com.ventry.Ventry.ui;

import com.ventry.Ventry.domain.model.Event;
import com.ventry.Ventry.persistence.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/event")
public class EventTemplateProvider {
    @Autowired
    private EventRepository eventRepository;

    @GetMapping("/list")
    public String listEvents(Model model) {
        model.addAttribute("events", eventRepository.findAll());
        return "event/event-list";
    }
}
