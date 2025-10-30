package com.ventry.Ventry.persistence;

import com.ventry.Ventry.domain.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
