package com.ventry.Ventry.infrastructure.entity;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@Embeddable
public class BookedPackageEntity {
    private Long packageId;
    private BigDecimal price;

    public BookedPackageEntity(Long packageId, BigDecimal price) {
        this.packageId = packageId;
        this.price = price;
    }
}
