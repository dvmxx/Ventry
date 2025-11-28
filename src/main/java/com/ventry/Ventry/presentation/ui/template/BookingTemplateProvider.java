package com.ventry.Ventry.presentation.ui.template;

import com.ventry.Ventry.application.dto.booking.BookingConfirmationDTO;
import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.application.dto.booking.CreateBookingDTO;
import com.ventry.Ventry.application.dto.event.EventSummaryDTO;
import com.ventry.Ventry.application.mapper.EventSummaryDtoMapper;
import com.ventry.Ventry.application.service.BookingService;
import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.repository.EventRepository;
import com.ventry.Ventry.presentation.ui.form.BookingForm;
import com.ventry.Ventry.presentation.ui.mapper.BookingFormMapper;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;

@Controller
@RequestMapping("/bookings")
public class BookingTemplateProvider {

    @Autowired
    BookingService bookingService;

    @Autowired
    BookingFormMapper bookingFormMapper;

    @Autowired
    EventRepository eventRepository;

    @Autowired
    EventSummaryDtoMapper eventSummaryDtoMapper;

    @GetMapping
    public String listBookings(Model model) {
        return "booking/booking-list";
    }

    @GetMapping("/create/{id}")
    public String showBookingForm(@PathVariable Long id, BookingForm bookingForm) {
        populateEventSummary(bookingForm, id);
        return "booking/booking-form";
    }

    @PostMapping("/create/{id}")
    public String handleBookingForm(@PathVariable Long id, @Valid BookingForm bookingForm, BindingResult bindingResult, Model model) {
        bookingForm.setEventId(id);

        if (bindingResult.hasErrors()) {
            populateEventSummary(bookingForm, id);
            return "booking/booking-form";
        }

        try {
            CreateBookingDTO dto = bookingFormMapper.toDto(bookingForm);
            BookingDTO booking = bookingService.createBooking(dto);
            BookingConfirmationDTO confirmation = bookingService.getBookingConfirmation(booking.id());

            model.addAttribute("booking", confirmation);

            return "booking/booking-confirmation";

        } catch (RuntimeException e) {
            populateEventSummary(bookingForm, id);
            bindingResult.rejectValue("participants", "error.participants", e.getMessage());

            return "booking/booking-form";
        }
    }

    private void populateEventSummary(BookingForm bookingForm, Long eventId) {
        Event event = eventRepository.findEventById(eventId);
        if (event.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found");
        }

        EventSummaryDTO summary = eventSummaryDtoMapper.toDto(event);

        bookingForm.setEventId(summary.id());
        bookingForm.setEventName(summary.name());
        bookingForm.setEventOrganizer(summary.organizer());
        bookingForm.setEventDescription(summary.description());
        bookingForm.setEventCategory(summary.category());
        bookingForm.setEventStartDate(summary.startDate());
        bookingForm.setEventStartTime(summary.startTime());
        bookingForm.setEventEndDate(summary.endDate());
        bookingForm.setEventEndTime(summary.endTime());
        bookingForm.setEventDuration(summary.duration());
        bookingForm.setEventLocation(summary.location());
        bookingForm.setEventMaxParticipants(summary.maxParticipants());
        bookingForm.setEventFreeParticipants(summary.availableCapacity());
        bookingForm.setEventPrice(summary.price());
        bookingForm.setEventRequirement(summary.requirement());
        bookingForm.setEventEquipment(summary.equipment());
        bookingForm.setEventAdditionalPackage(summary.additionalPackage());
        bookingForm.setEventAdditionalPackagePrice(summary.additionalPackagePrice());

        bookingForm.setParticipants(1);
        bookingForm.setAdditionalPackageAmount(0);
        bookingForm.setPrice(summary.price());
        bookingForm.setPackagePrice(BigDecimal.ZERO);
        bookingForm.setParticipantPrice(summary.price());
    }

}
