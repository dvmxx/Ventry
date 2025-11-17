package com.ventry.Ventry.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;

import com.ventry.Ventry.presentation.ui.form.EventForm;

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

        // If either date is null, skip this validation (other validators will handle
        // required fields)
        if (startDate == null || endDate == null) {
            return true;
        }

        // End date must be on or after start date
        if (endDate.isBefore(startDate)) {
            // Disable default constraint violation
            context.disableDefaultConstraintViolation();

            // Add field-specific error for startDate
            context.buildConstraintViolationWithTemplate("Start date must be on or before end date")
                    .addPropertyNode("startDate")
                    .addConstraintViolation();

            // Add field-specific error for endDate
            context.buildConstraintViolationWithTemplate("End date must be on or after start date")
                    .addPropertyNode("endDate")
                    .addConstraintViolation();

            return false;
        }

        return true;
    }
}
