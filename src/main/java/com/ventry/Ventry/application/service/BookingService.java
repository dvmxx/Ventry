package com.ventry.Ventry.application.service;

import com.ventry.Ventry.application.dto.booking.BookingConfirmationDTO;
import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.application.dto.booking.CreateBookingDTO;
import com.ventry.Ventry.application.dto.booking.ParticipantDTO;
import com.ventry.Ventry.presentation.ui.form.BookingForm;

import java.util.List;

public interface BookingService {
    BookingDTO createBooking(CreateBookingDTO dto);

    BookingConfirmationDTO getBookingConfirmation(Long bookingId);

    BookingDTO findBookingById(Long bookingId);

    List<BookingDTO> findBookingByEventId(Long eventId);

    List<BookingDTO> findAll();

    List<ParticipantDTO> findParticipantByBookingId(Long bookingId);

    BookingForm getEventSummary(BookingForm bookingForm, Long eventId);

    Long saveBooking(BookingForm bookingForm, Long eventId);

}
