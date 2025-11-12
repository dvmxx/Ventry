package com.ventry.Ventry.validation;

import com.ventry.Ventry.domain.dto.EventDTO;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;

public class DateRangeValidator implements ConstraintValidator<ValidDateRange, EventDTO> {

    @Override
    public void initialize(ValidDateRange constraintAnnotation) {
    }

    @Override
    public boolean isValid(EventDTO eventDTO, ConstraintValidatorContext context) {
        if (eventDTO == null) {
            return true;
        }

        LocalDate startDate = eventDTO.getStartDate();
        LocalDate endDate = eventDTO.getEndDate();

        // If either date is null, skip this validation (other validators will handle required fields)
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
