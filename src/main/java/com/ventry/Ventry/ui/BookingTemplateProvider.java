package com.ventry.Ventry.ui;

import com.ventry.Ventry.ui.form.BookingForm;
import com.ventry.Ventry.service.BookingService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Controller
@RequestMapping("/booking")
public class BookingTemplateProvider {

    @Autowired
    BookingService bookingService;

    @GetMapping("/create/{id}")
    //@ResponseBody
    public String showBookigForm(@PathVariable Long id, BookingForm bookingForm) {

        bookingForm = bookingService.getEventSummery(bookingForm, id);
        return "booking/booking-form";
    }

    @PostMapping("/create/*")
    public String handleBookingForm(@Valid BookingForm bookingForm, BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "booking/booking-form";
        }

            System.out.print("Booking Received!");
            return "redirect:/event/list";

    }
}

