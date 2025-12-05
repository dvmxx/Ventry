package com.ventry.Ventry.infrastructure.mapper;

import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.booking.Participant;
import com.ventry.Ventry.infrastructure.entity.ParticipantEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ParticipantEntityMapper {

    @Mapping(target = "id", ignore = true)
    ParticipantEntity toEntity(Participant domain);

    Participant toDomain(ParticipantEntity entity);

    List<Participant> toDomainList(List<ParticipantEntity> entityList);

    List<ParticipantEntity> toEntityList(List<Participant> domainList);

    default BookingId mapToBookingId(Long id) {
        return id != null ? new BookingId(id) : null;
    }

    default Long mapBookingIdToLong(BookingId bookingId) {
        return bookingId != null ? bookingId.value() : null;
    }
}
