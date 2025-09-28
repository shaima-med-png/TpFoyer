package tn.esprit.tpfoyer.Mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.tpfoyer.DTO.ReservationDto;
import tn.esprit.tpfoyer.entities.Reservation;

@Mapper(componentModel = "spring")
public interface ReservationMapper {
    @Mapping(target="estValid",source="estValid")
    ReservationDto toDto(Reservation reservation);
}
