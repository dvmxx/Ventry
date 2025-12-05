package com.ventry.Ventry.presentation.rest;

import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.application.dto.booking.CreateBookingDTO;
import com.ventry.Ventry.application.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/booking")
public class BookingRestController {

    @Autowired
    BookingService bookingService;

    @GetMapping("/list")
    public List<BookingDTO> getAllBookings() {
        return bookingService.findAll();
    }

    @GetMapping("/{id}")
    public BookingDTO getBooking(@PathVariable Long id) {
        return bookingService.findBookingById(id);
    }

    @GetMapping("/event/{eventId}")
    public List<BookingDTO> getBookingsByEventId(@PathVariable Long eventId) {
        return bookingService.findBookingByEventId(eventId);
    }

    @PostMapping
    public BookingDTO createBooking(@Valid @RequestBody CreateBookingDTO dto) {
        return bookingService.createBooking(dto);
    }
}
