package com.ventry.Ventry.presentation.rest;

import com.ventry.Ventry.application.dto.event.AdditionalPackageDTO;
import com.ventry.Ventry.application.dto.event.CreateAdditionalPackageDTO;
import com.ventry.Ventry.application.service.AdditionalPackageService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/additional-package")
public class AdditionalPackageRestController {

    @Autowired
    AdditionalPackageService additionalPackageService;

    @GetMapping("/list")
    public List<AdditionalPackageDTO> getAllAdditionalPackages() {
        return additionalPackageService.findAll();
    }

    @GetMapping("/{id}")
    public AdditionalPackageDTO getAdditionalPackage(@PathVariable Long id) {
        return additionalPackageService.findById(id);
    }

    @PostMapping
    public AdditionalPackageDTO createAdditionalPackage(@Valid @RequestBody CreateAdditionalPackageDTO dto) {
        return additionalPackageService.create(dto);
    }

    @DeleteMapping("/{id}")
    public void deleteAdditionalPackage(@PathVariable Long id) {
        additionalPackageService.delete(id);
    }
}
