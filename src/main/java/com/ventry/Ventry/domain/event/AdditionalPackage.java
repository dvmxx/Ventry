package com.ventry.Ventry.domain.event;

import com.ventry.Ventry.domain.booking.BookedPackage;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class AdditionalPackage {

    @EqualsAndHashCode.Include
    private AdditionalPackageId id;
    private String name;
    private String description;
    private BigDecimal price;
    private boolean isEquipment;

    public AdditionalPackage(AdditionalPackageId id, String name, String description, BigDecimal price) {
        this(id, name, description, price, false);
    }

    public AdditionalPackage(AdditionalPackageId id, String name, String description, BigDecimal price, boolean isEquipment) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.isEquipment = isEquipment;
    }

    public AdditionalPackage(String name, String description, BigDecimal price) {
        this(name, description, price, false);
    }

    public AdditionalPackage(String name, String description, BigDecimal price, boolean isEquipment) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.isEquipment = isEquipment;
    }

    public boolean isEmpty() {
        return name == null;
    }

    public BookedPackage book() {
        return new BookedPackage(this.id, this.price);
    }
}

