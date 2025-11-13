package com.ventry.Ventry.presentation;

import com.ventry.Ventry.presentation.form.BookingConfirmationForm;
import com.ventry.Ventry.presentation.form.BookingForm;
import com.ventry.Ventry.application.service.BookingServiceImplementation;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/booking")
public class BookingTemplateProvider {

    @Autowired
    BookingServiceImplementation bookingServiceImplementation;

    @GetMapping("/create/{id}")
    public String showBookigForm(@PathVariable Long id, BookingForm bookingForm) {

        bookingForm = bookingServiceImplementation.getEventSummery(bookingForm, id);
        return "booking/booking-form";
    }

    @PostMapping("/create/{id}")
    public String handleBookingForm(@PathVariable Long id, @Valid BookingForm bookingForm, BindingResult bindingResult, Model model) {

        if (bindingResult.hasErrors()) {
            bookingForm = bookingServiceImplementation.getEventSummery(bookingForm, id);
            return "booking/booking-form";
        }

        System.out.print("Booking Received!\n");

        try {
            Long bookingId = bookingServiceImplementation.saveBooking(bookingForm, id);
            BookingConfirmationForm bookingConfirmationForm = bookingServiceImplementation.getBookingSummery(bookingId);

            System.out.print("bookingConfirmationForm.getFirstName(): " + bookingConfirmationForm.getFirstName());

            model.addAttribute("bookingConfirmationForm", bookingConfirmationForm);
            return "/booking/booking-confirmation-success";

        } catch (RuntimeException e) {

            model.addAttribute("error", e.getMessage());
            return "/booking/booking-confirmation-fail";
        }



    }


}

