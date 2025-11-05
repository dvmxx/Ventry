package com.ventry.Ventry.ui;

import com.ventry.Ventry.ui.form.BookingForm;
import com.ventry.Ventry.service.BookingService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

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

}

