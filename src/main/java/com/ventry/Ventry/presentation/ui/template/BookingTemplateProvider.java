package com.ventry.Ventry.presentation.ui.template;

import com.ventry.Ventry.application.dto.booking.BookingConfirmationDTO;
import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.application.dto.booking.CreateBookingDTO;
import com.ventry.Ventry.application.service.BookingService;
import com.ventry.Ventry.presentation.ui.form.BookingForm;
import com.ventry.Ventry.presentation.ui.mapper.BookingFormMapper;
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

    @Autowired
    BookingFormMapper bookingFormMapper;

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
    public String handleBookingForm(@PathVariable Long id, @Valid BookingForm bookingForm, BindingResult bindingResult, Model model) {

        bookingForm.setEventId(id);

        if (bindingResult.hasErrors()) {
            bookingForm = bookingService.getEventSummary(bookingForm, id);
            return "booking/booking-form";
        }

        try {
            CreateBookingDTO dto = bookingFormMapper.toDto(bookingForm);
            BookingDTO booking = bookingService.createBooking(dto);
            BookingConfirmationDTO confirmation = bookingService.getBookingConfirmation(booking.id());

            model.addAttribute("booking", confirmation);

            return "booking/booking-confirmation";

        } catch (RuntimeException e) {
            bookingForm = bookingService.getEventSummary(bookingForm, id);
            bindingResult.rejectValue("participants", "error.participants", e.getMessage());

            return "booking/booking-form";
        }

    }

}
