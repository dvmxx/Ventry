package com.ventry.Ventry.infrastructure.repositoryImplementation;

import com.ventry.Ventry.domain.event.AdditionalPackage;
import com.ventry.Ventry.domain.event.AdditionalPackageId;
import com.ventry.Ventry.domain.repository.AdditionalPackageRepository;
import com.ventry.Ventry.infrastructure.entity.AdditionalPackageEntity;
import com.ventry.Ventry.infrastructure.jpa.JPAAdditionalPackageRepository;
import com.ventry.Ventry.infrastructure.mapper.AdditionalPackageEntityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AdditionalPackageRepositoryImplementation implements AdditionalPackageRepository {

    @Autowired
    JPAAdditionalPackageRepository jpaAdditionalPackageRepository;

    @Autowired
    AdditionalPackageEntityMapper additionalPackageEntityMapper;

    @Override
    public AdditionalPackage save(AdditionalPackage additionalPackage) {
        AdditionalPackageEntity entity = jpaAdditionalPackageRepository.save(
                additionalPackageEntityMapper.toEntity(additionalPackage));
        return additionalPackageEntityMapper.toDomain(entity);
    }

    @Override
    public AdditionalPackage findById(AdditionalPackageId id) {
        Optional<AdditionalPackageEntity> entityOptional = jpaAdditionalPackageRepository.findById(id.value());

        if (entityOptional.isPresent()) {
            return additionalPackageEntityMapper.toDomain(entityOptional.get());
        }

        return null;
    }

    @Override
    public List<AdditionalPackage> findAll() {
        List<AdditionalPackageEntity> entityList = jpaAdditionalPackageRepository.findAll();
        return additionalPackageEntityMapper.toDomainList(entityList);
    }

    @Override
    public void delete(AdditionalPackageId id) {
        jpaAdditionalPackageRepository.deleteById(id.value());
    }
}
