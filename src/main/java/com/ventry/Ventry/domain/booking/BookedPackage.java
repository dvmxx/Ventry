package com.ventry.Ventry.domain.booking;

import com.ventry.Ventry.domain.event.AdditionalPackageId;
import java.math.BigDecimal;

public record BookedPackage(
        AdditionalPackageId packageId,
        BigDecimal price,
        RentalState rentalState
) {
    public BookedPackage(AdditionalPackageId packageId, BigDecimal price) {
        this(packageId, price, RentalState.BOOKED);
    }
}
