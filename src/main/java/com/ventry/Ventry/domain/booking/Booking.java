package com.ventry.Ventry.domain.booking;

import com.ventry.Ventry.domain.customer.CustomerId;
import com.ventry.Ventry.domain.event.EventId;
import com.ventry.Ventry.domain.hiking.PathDifficulty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Booking {

    private final List<ParticipantId> participants = new ArrayList<>();

    @EqualsAndHashCode.Include
    private BookingId id;
    private EventId eventId;
    private CustomerId customerId;

    private LocalDateTime bookingDate;
    private BigDecimal bookingPrice;

    private PathDifficulty selectedPathDifficulty; //for hiking routes

    public Booking(EventId eventId, CustomerId customerId, LocalDateTime bookingDate, BigDecimal bookingPrice) {
        this.eventId = eventId;
        this.customerId = customerId;

        this.bookingDate = bookingDate;
        this.bookingPrice = bookingPrice;
    }

    public boolean isEmpty() {
        return customerId == null;
    }

    public int getNumberOfParticipants() {
        return this.participants.size();
    }

    public void addParticipant(ParticipantId participantId) {
        this.participants.add(participantId);
    }

    public void removeParticipant(ParticipantId participantId) {
        this.participants.remove(participantId);
    }

    public List<ParticipantId> getParticipants() {
        return List.copyOf(this.participants);
    }

    public void checkInParticipant(Participant participant) {
        if (!this.participants.contains(participant.getId())) {
            throw new IllegalArgumentException("Participant does not belong to this booking");
        }
        participant.checkIn();
    }

    public void checkOutParticipant(Participant participant) {
        if (!this.participants.contains(participant.getId())) {
            throw new IllegalArgumentException("Participant does not belong to this booking");
        }
        participant.checkOut();
    }

    public BookingPriceDetails calculatePrice(List<Participant> participants) {
        BigDecimal participantsPrice = bookingPrice.multiply(BigDecimal.valueOf(participants.size()));
        BigDecimal packagesPrice = BigDecimal.ZERO;

        for (Participant participant : participants) {
            for (BookedPackage bookedPackage : participant.getBookedPackages()) {
                packagesPrice = packagesPrice.add(bookedPackage.price());
            }
        }
        BigDecimal totalPrice = participantsPrice.add(packagesPrice);
        return new BookingPriceDetails(participantsPrice, packagesPrice, totalPrice);
    }

    public record BookingPriceDetails(BigDecimal participantsPrice, BigDecimal packagesPrice, BigDecimal totalPrice) {}
}
