package com.ventry.Ventry.application.mapper;


import com.ventry.Ventry.application.dto.hiking.HikingNodeDTO;
import com.ventry.Ventry.application.dto.hiking.HikingPathDTO;
import com.ventry.Ventry.application.dto.hiking.HikingRouteDTO;
import com.ventry.Ventry.domain.hiking.HikingNode;
import com.ventry.Ventry.domain.hiking.HikingPath;
import com.ventry.Ventry.domain.hiking.HikingRoute;
import com.ventry.Ventry.domain.hiking.HikingRouteId;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface HikingRouteDtoMapper {

    @Mapping(target = "id", source = "id.value")
    HikingRouteDTO toDto(HikingRoute hikingRoute);

    @Mapping(target = "id", source = "id", qualifiedByName = "stringToRouteId")
    HikingRoute toDomain(HikingRouteDTO dto);
    HikingNodeDTO toDto(HikingNode node);
    HikingNode toDomain(HikingNodeDTO dto);
    HikingPathDTO toDto(HikingPath path);
    HikingPath toDomain(HikingPathDTO dto);
    List<HikingRouteDTO> toDtoList(List<HikingRoute> routes);
    List<HikingRoute> toDomainList(List<HikingRouteDTO> dtos);

    @Named("stringToRouteId")
    default HikingRouteId stringToRouteId(String id) {
        return id != null ? HikingRouteId.of(id) : null;
    }
}
