package com.ventry.Ventry.infrastructure.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class ParticipantEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long bookingId;
    private String firstName;
    private String lastName;
    private boolean present;
    private boolean equipmentReserved;
    private boolean equipmentHandedOut;
    private boolean additionalPackageReserved;
    private boolean additionalPackageHandedOut;

    public ParticipantEntity(Long id, Long bookingId, String firstName, String lastName, boolean present,
                             boolean equipmentReserved, boolean equipmentHandedOut, boolean additionalPackageReserved,
                             boolean additionalPackageHandedOut) {
        this.id = id;
        this.bookingId = bookingId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.present = present;
        this.equipmentReserved = equipmentReserved;
        this.equipmentHandedOut = equipmentHandedOut;
        this.additionalPackageReserved = additionalPackageReserved;
        this.additionalPackageHandedOut = additionalPackageHandedOut;
    }
}
