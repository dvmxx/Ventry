package com.ventry.Ventry.presentation.ui.template;

import com.ventry.Ventry.application.service.BookingService;
import com.ventry.Ventry.presentation.ui.form.BookingConfirmationForm;
import com.ventry.Ventry.presentation.ui.form.BookingForm;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/bookings")
public class BookingTemplateProvider {

    @Autowired
    BookingService bookingService;

    @GetMapping
    public String listBookings(Model model) {
        return "booking/booking-list";
    }

    @GetMapping("/create/{id}")
    public String showBookingForm(@PathVariable Long id, BookingForm bookingForm) {

        bookingForm = bookingService.getEventSummary(bookingForm, id);
        return "booking/booking-form";
    }

    @PostMapping("/create/{id}")
    public String handleBookingForm(@PathVariable Long id, @Valid BookingForm bookingForm, BindingResult bindingResult,
                                    Model model) {

        if (bindingResult.hasErrors()) {
            bookingForm = bookingService.getEventSummary(bookingForm, id);
            return "booking/booking-form";
        }

        System.out.print("Booking Received!\n");

        try {
            Long bookingId = bookingService.saveBooking(bookingForm, id);
            BookingConfirmationForm bookingConfirmationForm = bookingService.getBookingSummary(bookingId);

            System.out.print("bookingConfirmationForm.getFirstName(): " + bookingConfirmationForm.getFirstName());

            model.addAttribute("bookingConfirmationForm", bookingConfirmationForm);
            return "/booking/booking-confirmation-success";

        } catch (RuntimeException e) {

            model.addAttribute("error", e.getMessage());
            return "/booking/booking-confirmation-fail";
        }

    }

}
