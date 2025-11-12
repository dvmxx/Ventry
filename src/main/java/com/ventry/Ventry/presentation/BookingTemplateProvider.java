package com.ventry.Ventry.presentation;

import com.ventry.Ventry.domain.dto.BookingConfirmationDTO;
import com.ventry.Ventry.domain.dto.BookingDTO;
import com.ventry.Ventry.application.service.BookingServiceImpl;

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
    BookingServiceImpl bookingServiceImpl;

    @GetMapping("/create/{id}")
    public String showBookigForm(@PathVariable Long id, BookingDTO bookingDTO) {

        bookingDTO = bookingServiceImpl.getEventSummery(bookingDTO, id);
        return "booking/booking-form";
    }

    @PostMapping("/create/{id}")
    public String handleBookingForm(@PathVariable Long id, @Valid BookingDTO bookingDTO, BindingResult bindingResult, Model model) {

        if (bindingResult.hasErrors()) {
            bookingDTO = bookingServiceImpl.getEventSummery(bookingDTO, id);
            return "booking/booking-form";
        }

        System.out.print("Booking Received!\n");

        try {
            Long bookingId = bookingServiceImpl.saveBooking(bookingDTO, id);
            BookingConfirmationDTO bookingConfirmationDTO = bookingServiceImpl.getBookingSummery(bookingId);

            System.out.print("bookingConfirmationForm.getFirstName(): " + bookingConfirmationDTO.getFirstName());

            model.addAttribute("bookingConfirmationForm", bookingConfirmationDTO);
            return "/booking/booking-confirmation-success";

        } catch (RuntimeException e) {

            model.addAttribute("error", e.getMessage());
            return "/booking/booking-confirmation-fail";
        }



    }


}

