package com.ventry.Ventry.application.service;

import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.application.dto.booking.CreateBookingDTO;
import com.ventry.Ventry.presentation.ui.form.BookingConfirmationForm;
import com.ventry.Ventry.presentation.ui.form.BookingForm;

import java.util.List;

public interface BookingService {
    BookingDTO createBooking(CreateBookingDTO dto);
    BookingDTO findBookingById(Long bookingId);
    List<BookingDTO> findAll();

    //old ones
    BookingForm getEventSummary(BookingForm bookingForm, Long eventId);
    Long saveBooking(BookingForm bookingForm, Long eventId);
    BookingConfirmationForm getBookingSummery(Long bookingId);
}
