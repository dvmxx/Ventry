package com.ventry.Ventry.application.service;

import com.ventry.Ventry.application.dto.event.AdditionalPackageDTO;
import com.ventry.Ventry.application.dto.event.CreateAdditionalPackageDTO;

import java.util.List;

public interface AdditionalPackageService {
    AdditionalPackageDTO create(CreateAdditionalPackageDTO dto);

    AdditionalPackageDTO findById(Long id);

    List<AdditionalPackageDTO> findAll();

    List<AdditionalPackageDTO> findByEvent(Long eventId);

    void delete(Long id);
}
