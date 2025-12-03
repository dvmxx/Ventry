package com.ventry.Ventry.domain.booking;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Participant {
    private BookingId bookingId;
    private String firstName;
    private String lastName;
    private boolean present;
    private boolean equipmentReserved;
    private boolean equipmentHandedOut;
    private boolean additionalPackageReserved;
    private boolean additionalPackageHandedOut;

    public Participant(BookingId bookingId, String firstName, String lastName, boolean equipmentReserved, boolean additionalPackageReserved) {
        this.bookingId = bookingId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.equipmentReserved = equipmentReserved;
        this.additionalPackageReserved = additionalPackageReserved;
        this.present = false;
        this.equipmentHandedOut = false;
        this.additionalPackageHandedOut = false;
    }
}
