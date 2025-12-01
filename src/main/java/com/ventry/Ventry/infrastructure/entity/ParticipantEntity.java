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
    private boolean equipmentHandedOut;
    private boolean additionalPackageHandedOut;

    public ParticipantEntity(boolean gotAdditionalPackage, boolean gotEquipment, boolean present, String lastName, String firstName, Long bookingId) {
        this.additionalPackageHandedOut = gotAdditionalPackage;
        this.equipmentHandedOut = gotEquipment;
        this.present = present;
        this.lastName = lastName;
        this.firstName = firstName;
        this.bookingId = bookingId;
    }
}
