package com.ventry.Ventry.presentation.ui.form;

import com.ventry.Ventry.infrastructure.entity.BookingEntity;
import com.ventry.Ventry.infrastructure.entity.CustomerEntity;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@ToString
@NoArgsConstructor
public class BookingForm {

    // Display Information
    private Long eventId;
    private String eventName;
    private String eventLocation;
    private String eventDescription;
    private String eventOrganizer;
    private String eventCategory;
    private int eventMaxParticipants;
    private int eventFreeParticipants;
    private LocalDate eventStartDate;
    private LocalDate eventEndDate;
    private LocalTime eventStartTime;
    private LocalTime eventEndTime;
    private String eventDuration;
    private BigDecimal eventPrice;
    private String eventRequirement;
    private String eventEquipment;
    private String eventAdditionalPackage;
    private BigDecimal eventAdditionalPackagePrice;

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must be less than 100 characters")
    private String firstName;

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must be less than 100 characters")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Size(max = 100, message = "Email must be less than 100 characters")
    private String email;

    @NotBlank(message = "Phone Number is required")
    @Size(max = 100, message = "Phone Number must be less than 100 characters")
    private String phone;

    @NotBlank(message = "Address is required")
    @Size(max = 100, message = "Address must be less than 100 characters")
    private String address;

    @NotBlank(message = "City is required")
    @Size(max = 100, message = "City must be less than 100 characters")
    private String city;

    @NotBlank(message = "State is required")
    @Size(max = 100, message = "State must be less than 100 characters")
    private String state;

    @NotBlank(message = "Zipcode is required")
    @Size(max = 100, message = "Zipcode must be less than 100 characters")
    private String zip;

    @NotBlank(message = "Country is required")
    @Size(max = 100, message = "Country must be less than 100 characters")
    private String country;

    @Positive(message = "Number of participants is required")
    private int participants;

    @PositiveOrZero(message = "Additional Package Amount must be greater then 0")
    private int additionalPackageAmount;

    private BigDecimal price;
    private BigDecimal packagePrice;
    private BigDecimal participantPrice;

    public CustomerEntity toCustomer() {
        return new CustomerEntity();
    }

    public BookingEntity toBooking() {
        return new BookingEntity();
    }
}
