package com.ventry.Ventry.presistence;

import com.ventry.Ventry.domain.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
