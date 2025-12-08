package com.ventry.Ventry.domain.booking;

import com.ventry.Ventry.domain.event.AdditionalPackageId;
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
public class Participant {
    private final List<BookedPackage> bookedPackages = new ArrayList<>();
    @EqualsAndHashCode.Include
    private ParticipantId id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private LocalDateTime checkedInAt;
    private LocalDateTime checkedOutAt;

    public Participant(String firstName, String lastName, String email, String phone) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.checkedInAt = null;
        this.checkedOutAt = null;
    }

    public void checkIn() {
        this.checkedInAt = LocalDateTime.now();
    }

    public void checkOut() {
        this.checkedOutAt = LocalDateTime.now();
    }

    public void bookPackage(AdditionalPackageId packageId, BigDecimal price) {
        this.bookedPackages.add(new BookedPackage(packageId, price));
    }

    public List<BookedPackage> getBookedPackages() {
        return List.copyOf(this.bookedPackages);
    }

    public void setId(ParticipantId id) {
        this.id = id;
    }
}
