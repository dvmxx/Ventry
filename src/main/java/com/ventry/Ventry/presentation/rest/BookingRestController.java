package com.ventry.Ventry.presentation.rest;

import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.application.dto.booking.CreateBookingDTO;
import com.ventry.Ventry.application.dto.booking.ParticipantDTO;
import com.ventry.Ventry.application.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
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

    @GetMapping("/{id}/participants")
    public List<ParticipantDTO> getParticipantsByBookingId(@PathVariable Long id) {
        return bookingService.findParticipantByBookingId(id);
    }

    @GetMapping("/event/{eventId}")
    public List<BookingDTO> getBookingsByEventId(@PathVariable Long eventId) {
        return bookingService.findBookingByEventId(eventId);
    }

    @PostMapping
    public BookingDTO createBooking(@Valid @RequestBody CreateBookingDTO dto) {
        return bookingService.createBooking(dto);
    }

    @PostMapping("/{bookingId}/participant/{participantId}/check-in")
    public void checkInParticipant(@PathVariable Long bookingId, @PathVariable Long participantId) {
        bookingService.checkInParticipant(bookingId, participantId);
    }

    @PostMapping("/{bookingId}/participant/{participantId}/check-out")
    public void checkOutParticipant(@PathVariable Long bookingId, @PathVariable Long participantId) {
        bookingService.checkOutParticipant(bookingId, participantId);
    }
}
