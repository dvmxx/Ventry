package com.ventry.Ventry.presentation.service;

import com.ventry.Ventry.presentation.ui.form.BookingConfirmationForm;
import com.ventry.Ventry.presentation.ui.form.BookingForm;

public interface BookingService {
    public Long saveNewBooking(BookingForm bookingForm, Long eventId);

    public BookingConfirmationForm getBookingSummery(Long bookingId);

    public BookingForm getEventSummary(BookingForm bookingForm, Long eventId);
}
