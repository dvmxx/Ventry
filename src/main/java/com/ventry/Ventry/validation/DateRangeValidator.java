package com.ventry.Ventry.validation;

import com.ventry.Ventry.ui.form.EventForm;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;

public class DateRangeValidator implements ConstraintValidator<ValidDateRange, EventForm> {

    @Override
    public void initialize(ValidDateRange constraintAnnotation) {
    }

    @Override
    public boolean isValid(EventForm eventForm, ConstraintValidatorContext context) {
        if (eventForm == null) {
            return true;
        }

        LocalDate startDate = eventForm.getStartDate();
        LocalDate endDate = eventForm.getEndDate();

        // If either date is null, skip this validation (other validators will handle required fields)
        if (startDate == null || endDate == null) {
            return true;
        }

        // End date must be on or after start date
        return !endDate.isBefore(startDate);
    }
}
