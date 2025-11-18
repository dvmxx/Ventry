package com.ventry.Ventry.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;
import java.lang.reflect.Method;

import com.ventry.Ventry.presentation.ui.form.EventForm;

public class DateRangeValidator implements ConstraintValidator<ValidDateRange, Object> {

    @Override
    public void initialize(ValidDateRange constraintAnnotation) {
    }

    @Override
    public boolean isValid(Object object, ConstraintValidatorContext context) {
        if (object == null) {
            return true;
        }

        try {
            //reflection
            LocalDate startDate = getFieldValue(object, "startDate");
            LocalDate endDate = getFieldValue(object, "endDate");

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
        } catch (Exception e) {
            return true;
        }
    }

    private LocalDate getFieldValue(Object object, String fieldName) throws Exception {
        //fields accessed via methods with field name (records)
        try {
            Method method = object.getClass().getMethod(fieldName);
            Object value = method.invoke(object);
            return (LocalDate) value;
        } catch (NoSuchMethodException e) {
            //for reg class -> getter
            String getterName = "get" + fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1);
            Method method = object.getClass().getMethod(getterName);
            Object value = method.invoke(object);
            return (LocalDate) value;
        }
    }
}
