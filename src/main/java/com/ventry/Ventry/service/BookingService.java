package com.ventry.Ventry.service;

import com.ventry.Ventry.domain.model.Event;
import com.ventry.Ventry.persistence.BookingRepository;
import com.ventry.Ventry.persistence.EventRepository;
import com.ventry.Ventry.ui.form.BookingForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private EventService eventService;

/*
* @TODO Move to EventService
*
* I Put this here because I didn't want to interfere with other peoples commits.
* Needs to be relocated to EventService at a future point.
* */
    @Autowired
    private EventRepository eventRepository;

    @Transactional
    public BookingForm getEventSummery(BookingForm bookingForm, Long eventId) {

        Optional<Event> test = eventRepository.findById(eventId);
        Event event = test.orElseThrow();

        bookingForm.setEventId(event.getId());
        bookingForm.setEventName(event.getName());
        bookingForm.setEventOrganizer(event.getOrganizer());
        bookingForm.setEventDescription(event.getDescription());
        bookingForm.setEventCategory(event.getCategory());
        bookingForm.setEventStartDate(event.getStartDate());
        bookingForm.setEventStartTime(event.getStartTime());
        bookingForm.setEventEndDate(event.getEndDate());
        bookingForm.setEventEndTime(event.getEndTime());
        bookingForm.setEventDuration(eventService.calculateEventDuration(eventId));
        bookingForm.setEventLocation(event.getLocation());
        bookingForm.setEventMaxParticipants(event.getMaxParticipants());
        bookingForm.setEventFreeParticipants(25);
        bookingForm.setEventPrice(event.getPrice());
        bookingForm.setEventRequirement(event.getRequirement());
        bookingForm.setEventEquipment(event.getEquipment());
        bookingForm.setEventAdditionalPackage(event.getAdditionalPackage());

        bookingForm.setParticipants(1);
        bookingForm.setAdditionalPackageAmount(0);
        bookingForm.setPrice(event.getPrice());
        bookingForm.setEventAdditionalPackagePrice(new BigDecimal("10.0"));
        bookingForm.setPackagePrice(new BigDecimal("0.0"));
        bookingForm.setParticipantPrice(event.getPrice());


        return bookingForm;
    }
    // End of TODO
}
