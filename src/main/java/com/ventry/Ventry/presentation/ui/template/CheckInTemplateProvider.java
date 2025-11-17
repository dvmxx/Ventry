package com.ventry.Ventry.presentation.ui.template;

import com.ventry.Ventry.application.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;

@Controller
@RequestMapping("/check-in")
public class CheckInTemplateProvider {

    @Autowired
    EventService eventService;

    @GetMapping("/list")
    public String listTodaysEvents(Model model) {

        LocalDate date = LocalDate.now();
        model.addAttribute("date", date);
        model.addAttribute("events", eventService.findEventByStartDate(date));

     return "check-in/check-in-event-list";
    }
}
