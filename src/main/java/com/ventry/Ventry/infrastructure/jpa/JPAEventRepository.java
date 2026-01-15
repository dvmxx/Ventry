package com.ventry.Ventry.infrastructure.jpa;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ventry.Ventry.infrastructure.entity.EventEntity;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface JPAEventRepository extends JpaRepository<EventEntity, Long> {

    public List<EventEntity> findEventByStartDate(LocalDate startDate, Sort sort);

    List<EventEntity> findByNameContainingIgnoreCase(String name);

    List<EventEntity> findByNameContainingIgnoreCaseAndPriceLessThanEqual(String name, Double price);

    List<EventEntity> findByPriceLessThanEqual(Double price);

    List<EventEntity> findByNameContainingIgnoreCaseAndPriceLessThanEqualAndCategoryId(String name, Double price, Long categoryId);

    List<EventEntity> findByNameContainingIgnoreCaseAndCategoryId(String name, Long categoryId);

    List<EventEntity> findByPriceLessThanEqualAndCategoryId(Double price, Long categoryId);

    List<EventEntity> findByCategoryId(Long categoryId);
}
