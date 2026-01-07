package com.ventry.Ventry.presentation.ui.template;

import com.ventry.Ventry.application.dto.booking.BookingConfirmationDTO;
import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.application.dto.booking.CreateBookingDTO;
import com.ventry.Ventry.application.dto.event.EventSummaryDTO;
import com.ventry.Ventry.application.mapper.EventSummaryDtoMapper;
import com.ventry.Ventry.application.service.AdditionalPackageService;
import com.ventry.Ventry.application.service.BookingService;
import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.event.EventId;
import com.ventry.Ventry.domain.repository.EventRepository;
import com.ventry.Ventry.presentation.ui.form.BookingForm;
import com.ventry.Ventry.presentation.ui.mapper.BookingFormMapper;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;

@Controller
@RequestMapping("/bookings")
@SessionAttributes("bookingForm")
public class BookingTemplateProvider {

    private static final Logger logger = LoggerFactory.getLogger(BookingTemplateProvider.class);

    @ModelAttribute("bookingForm")
    public BookingForm bookingForm() {
        return new BookingForm();
    }

    @Autowired
    BookingService bookingService;

    @Autowired
    BookingFormMapper bookingFormMapper;

    @Autowired
    EventRepository eventRepository;

    @Autowired
    EventSummaryDtoMapper eventSummaryDtoMapper;

    @Autowired
    AdditionalPackageService additionalPackageService;

    @GetMapping
    public String listBookings(Model model) {
        return "booking/booking-list";
    }

    @GetMapping("/event/{id}")
    public String listBookingsByEvent(@PathVariable Long id, Model model) {
        model.addAttribute("bookings", bookingService.findBookingByEventId(id));
        model.addAttribute("eventId", id);
        return "booking/booking-list-by-event";
    }

    @GetMapping("/create/{eventId}/step/{step}")
    public String showStep(@PathVariable Long eventId,
            @PathVariable int step,
            @ModelAttribute("bookingForm") BookingForm bookingForm,
            Model model) {

        bookingForm.setEventId(eventId);
        populateEventSummary(model, eventId);
        populateAdditionalPackages(model, eventId);

        return "booking/booking-form-step-" + step;
    }

    @PostMapping("/create/{eventId}/step/1")
    public String processStep1(@ModelAttribute("bookingForm") BookingForm form, @PathVariable Long eventId) {
        return "redirect:/bookings/create/" + eventId + "/step/2";
    }

    @PostMapping("/create/{eventId}/step/2")
    public String processStep2(@ModelAttribute("bookingForm") BookingForm form, @PathVariable Long eventId) {
        return "redirect:/bookings/create/" + eventId + "/step/3";
    }

    @PostMapping("/create/{eventId}/finish")
    public String completeBooking(@ModelAttribute("bookingForm") BookingForm form,
            SessionStatus status) {
        bookingService.createBooking(bookingFormMapper.toDto(form));
        status.setComplete();

        try {
            CreateBookingDTO dto = bookingFormMapper.toDto(form);
            BookingDTO booking = bookingService.createBooking(dto);

            status.setComplete(); // clear session buffer

            return "redirect:/bookings/confirmation/" + booking.id();
        } catch (RuntimeException e) {
            logger.error("Error finalizing booking", e);
            return "booking/booking-form-step-3";
        }
    }

    // @GetMapping("/create/{eventId}")
    // public String showBookingForm(@PathVariable Long eventId, BookingForm
    // bookingForm, Model model) {
    // populateEventSummary(model, eventId);
    // populateAdditionalPackages(model, eventId);
    // return "booking/booking-form";
    // }

    // @PostMapping("/create/{id}")
    // public String handleBookingForm(@PathVariable Long id, @Valid BookingForm
    // bookingForm, BindingResult bindingResult,
    // Model model) {
    // bookingForm.setEventId(id);

    // if (bindingResult.hasErrors()) {
    // populateEventSummary(model, id);
    // populateAdditionalPackages(model, id);
    // return "booking/booking-form";
    // }

    // try {
    // CreateBookingDTO dto = bookingFormMapper.toDto(bookingForm);
    // BookingDTO booking = bookingService.createBooking(dto);

    // // Use redirect to commit transaction before rendering confirmation
    // return "redirect:/bookings/confirmation/" + booking.id();

    // } catch (RuntimeException e) {
    // populateEventSummary(model, id);
    // populateAdditionalPackages(model, id);

    // bindingResult.reject("booking", e.getMessage());
    // logger.error("Error creating booking", e);

    // return "booking/booking-form";
    // }
    // }

    @GetMapping("/confirmation/{bookingId}")
    public String showBookingConfirmation(@PathVariable Long bookingId, Model model) {
        BookingConfirmationDTO confirmation = bookingService.getBookingConfirmation(bookingId);
        model.addAttribute("booking", confirmation);
        return "booking/booking-confirmation";
    }

    private void populateAdditionalPackages(Model model, Long eventId) {
        var packages = additionalPackageService.findByEvent(eventId);
        model.addAttribute("additionalPackages", packages);
    }

    private void populateEventSummary(Model model, Long eventId) {
        Event event = eventRepository.findEventById(new EventId(eventId));
        if (event == null || event.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found");
        }
        model.addAttribute("eventSummary", eventSummaryDtoMapper.toDto(event));
        // EventSummaryDTO summary = eventSummaryDtoMapper.toDto(event);
        // bookingFormMapper.populateEventFields(bookingForm, summary);

        // bookingForm.setPackagePrice(BigDecimal.ZERO);
    }

}
