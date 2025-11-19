package com.ventry.Ventry.infrastructure.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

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

    public ParticipantEntity() {

    }

    public ParticipantEntity(boolean gotAdditionalPackage, boolean gotEquipment, boolean present, String lastName, String firstName, Long bookingId) {
        this.additionalPackageHandedOut = gotAdditionalPackage;
        this.equipmentHandedOut = gotEquipment;
        this.present = present;
        this.lastName = lastName;
        this.firstName = firstName;
        this.bookingId = bookingId;
    }

    // Getters

    public Long getId() {
        return id;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public boolean isPresent() {
        return present;
    }

    public boolean isEquipmentHandedOut() {
        return equipmentHandedOut;
    }

    public boolean isAdditionalPackageHandedOut() {
        return additionalPackageHandedOut;
    }


    // Setters

    public void setId(Long id) {
        this.id = id;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setPresent(boolean present) {
        this.present = present;
    }

    public void setEquipmentHandedOut(boolean equipmentHandedOut) {
        this.equipmentHandedOut = equipmentHandedOut;
    }

    public void setAdditionalPackageHandedOut(boolean additionalPackageHandedOut) {
        this.additionalPackageHandedOut = additionalPackageHandedOut;
    }
}
