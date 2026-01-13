package com.ventry.Ventry.application.serviceImplementation;

import com.ventry.Ventry.application.dto.event.AdditionalPackageDTO;
import com.ventry.Ventry.application.dto.event.CreateAdditionalPackageDTO;
import com.ventry.Ventry.application.mapper.AdditionalPackageDtoMapper;
import com.ventry.Ventry.application.service.AdditionalPackageService;
import com.ventry.Ventry.domain.event.AdditionalPackage;
import com.ventry.Ventry.domain.event.AdditionalPackageId;
import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.event.EventId;
import com.ventry.Ventry.domain.repository.AdditionalPackageRepository;
import com.ventry.Ventry.domain.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdditionalPackageServiceImplementation implements AdditionalPackageService {

    @Autowired
    private AdditionalPackageRepository additionalPackageRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private AdditionalPackageDtoMapper additionalPackageDtoMapper;

    @Transactional
    @Override
    public AdditionalPackageDTO create(CreateAdditionalPackageDTO dto) {
        AdditionalPackage additionalPackage = additionalPackageDtoMapper.toDomain(dto);
        AdditionalPackage saved = additionalPackageRepository.save(additionalPackage);
        return additionalPackageDtoMapper.toDto(saved);
    }

    @Transactional
    @Override
    public AdditionalPackageDTO findById(Long id) {
        AdditionalPackage additionalPackage = additionalPackageRepository.findById(new AdditionalPackageId(id));
        if (additionalPackage == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Additional package not found");
        }
        return additionalPackageDtoMapper.toDto(additionalPackage);
    }

    @Transactional
    @Override
    public List<AdditionalPackageDTO> findAll() {
        List<AdditionalPackage> packages = additionalPackageRepository.findAll();
        return additionalPackageDtoMapper.toDtoList(packages);
    }

    @Transactional
    @Override
    public List<AdditionalPackageDTO> findByEvent(Long eventId) {
        Event event = eventRepository.findEventById(new EventId(eventId));
        if (event == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found");
        }
        return event.getAdditionalPackages().stream()
                .map(additionalPackageId -> additionalPackageRepository.findById(additionalPackageId))
                .map(additionalPackageDtoMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional
    @Override
    public void delete(Long id) {
        additionalPackageRepository.delete(new AdditionalPackageId(id));
    }
}

