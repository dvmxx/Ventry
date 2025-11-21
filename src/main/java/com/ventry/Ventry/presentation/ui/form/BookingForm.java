package com.ventry.Ventry.presentation.ui.form;

import com.ventry.Ventry.infrastructure.entity.BookingEntity;
import com.ventry.Ventry.infrastructure.entity.CustomerEntity;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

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

    public Long getEventId() {
        return eventId;
    }

    public void setEventId(Long eventId) {
        this.eventId = eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public String getEventLocation() {
        return eventLocation;
    }

    public void setEventLocation(String eventLocation) {
        this.eventLocation = eventLocation;
    }

    public String getEventDescription() {
        return eventDescription;
    }

    public void setEventDescription(String eventDescription) {
        this.eventDescription = eventDescription;
    }

    public String getEventOrganizer() {
        return eventOrganizer;
    }

    public void setEventOrganizer(String eventOrganizer) {
        this.eventOrganizer = eventOrganizer;
    }

    public String getEventCategory() {
        return eventCategory;
    }

    public void setEventCategory(String eventCategory) {
        this.eventCategory = eventCategory;
    }

    public int getEventMaxParticipants() {
        return eventMaxParticipants;
    }

    public void setEventMaxParticipants(int eventMaxParticipants) {
        this.eventMaxParticipants = eventMaxParticipants;
    }

    public int getEventFreeParticipants() {
        return eventFreeParticipants;
    }

    public void setEventFreeParticipants(int eventFreeParticipants) {
        this.eventFreeParticipants = eventFreeParticipants;
    }

    public LocalDate getEventStartDate() {
        return eventStartDate;
    }

    public void setEventStartDate(LocalDate eventStartDate) {
        this.eventStartDate = eventStartDate;
    }

    public LocalDate getEventEndDate() {
        return eventEndDate;
    }

    public void setEventEndDate(LocalDate eventEndDate) {
        this.eventEndDate = eventEndDate;
    }

    public LocalTime getEventStartTime() {
        return eventStartTime;
    }

    public void setEventStartTime(LocalTime eventStartTime) {
        this.eventStartTime = eventStartTime;
    }

    public LocalTime getEventEndTime() {
        return eventEndTime;
    }

    public void setEventEndTime(LocalTime eventEndTime) {
        this.eventEndTime = eventEndTime;
    }

    public String getEventDuration() {
        return eventDuration;
    }

    public void setEventDuration(String eventDuration) {
        this.eventDuration = eventDuration;
    }

    public BigDecimal getEventPrice() {
        return eventPrice;
    }

    public void setEventPrice(BigDecimal eventPrice) {
        this.eventPrice = eventPrice;
    }

    public String getEventRequirement() {
        return eventRequirement;
    }

    public void setEventRequirement(String eventRequirement) {
        this.eventRequirement = eventRequirement;
    }

    public String getEventEquipment() {
        return eventEquipment;
    }

    public void setEventEquipment(String eventEquipment) {
        this.eventEquipment = eventEquipment;
    }

    public String getEventAdditionalPackage() {
        return eventAdditionalPackage;
    }

    public void setEventAdditionalPackage(String eventAdditionalPackage) {
        this.eventAdditionalPackage = eventAdditionalPackage;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getZip() {
        return zip;
    }

    public void setZip(String zip) {
        this.zip = zip;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getParticipants() {
        return participants;
    }

    public void setParticipants(int participants) {
        this.participants = participants;
    }

    public int getAdditionalPackageAmount() {
        return additionalPackageAmount;
    }

    public void setAdditionalPackageAmount(int additionalPackageAmount) {
        this.additionalPackageAmount = additionalPackageAmount;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getEventAdditionalPackagePrice() {
        return eventAdditionalPackagePrice;
    }

    public void setEventAdditionalPackagePrice(BigDecimal eventAdditionalPackagePrice) {
        this.eventAdditionalPackagePrice = eventAdditionalPackagePrice;
    }

    public BigDecimal getPackagePrice() {
        return packagePrice;
    }

    public void setPackagePrice(BigDecimal packagePrice) {
        this.packagePrice = packagePrice;
    }

    public BigDecimal getParticipantPrice() {
        return participantPrice;
    }

    public void setParticipantPrice(BigDecimal participantPrice) {
        this.participantPrice = participantPrice;
    }

    public CustomerEntity toCustomer() {
        return new CustomerEntity();
    }

    public BookingEntity toBooking() {
        return new BookingEntity();
    }
}
