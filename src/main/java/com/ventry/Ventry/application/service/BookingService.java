package com.ventry.Ventry.application.service;

import com.ventry.Ventry.application.dto.booking.*;
import com.ventry.Ventry.presentation.ui.form.BookingForm;

import java.util.List;

public interface BookingService {
    BookingDTO createBooking(CreateBookingDTO dto);

    BookingConfirmationDTO getBookingConfirmation(Long bookingId);

    BookingDTO findBookingById(Long bookingId);

    List<CheckInBookingDTO> findCheckInBookingByEventId(Long eventId);

    List<BookingDTO> findAll();

    List<ParticipantDTO> findParticipantByBookingId(Long bookingId);

    Long saveBooking(BookingForm bookingForm, Long eventId);

    List<BookingDTO> findBookingByEventId(Long eventId);

    CheckInInfoDTO summarizeCheckInState(Long eventId);
    void checkInParticipant(Long bookingId, Long participantId);

    void checkOutParticipant(Long bookingId, Long participantId);

}
