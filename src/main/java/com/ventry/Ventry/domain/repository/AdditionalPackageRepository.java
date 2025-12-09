package com.ventry.Ventry.domain.repository;

import com.ventry.Ventry.domain.event.AdditionalPackage;
import com.ventry.Ventry.domain.event.AdditionalPackageId;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdditionalPackageRepository {
    AdditionalPackage save(AdditionalPackage additionalPackage);

    AdditionalPackage findById(AdditionalPackageId id);

    List<AdditionalPackage> findAll();

    void delete(AdditionalPackageId id);
}
