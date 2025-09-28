package tn.esprit.tpfoyer.Mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.tpfoyer.DTO.ReservationDto;
import tn.esprit.tpfoyer.DTO.UniversiteDto;
import tn.esprit.tpfoyer.entities.Reservation;
import tn.esprit.tpfoyer.entities.Universite;

@Mapper(componentModel = "spring")
public interface UniversityMapper {
    @Mapping(target="nameUniversite",source="nameUniversite")
    UniversiteDto toDto(Universite universite);
}
