package com.ventry.Ventry.presentation.ui.template;

import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.application.service.BookingService;
import com.ventry.Ventry.application.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
@RequestMapping("/checkins")
public class CheckInTemplateProvider {

    @Autowired
    EventService eventService;

    @Autowired
    BookingService bookingService;

    @GetMapping()
    public String listTodaysEvents(@RequestParam(name = "date", required = false) String dateParam, Model model) {

        LocalDate date;
        if (dateParam != null && !dateParam.isEmpty()) {
            // Parse the provided date string into a LocalDate object
            date = LocalDate.parse(dateParam);
        } else {
            // Default to today's date
            date = LocalDate.now();
        }
        model.addAttribute("date", date);
        model.addAttribute("events", eventService.findEventByStartDate(date));

     return "check-in/check-in-event-list";
    }


    @GetMapping("/{eventId}")
    public String CheckInOverview(@PathVariable Long eventId, Model model) {

        List<BookingDTO> bookings = bookingService.findBookingByEventId(eventId);

        return "check-in/check-in";
    }

    @GetMapping("/{eventId}/{bookingId}")
    public String ChckInDetailView(@PathVariable Long eventId, @PathVariable Long bookingId,Model model) {

        return "check-in/check-in";
    }
}
