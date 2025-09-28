package tn.esprit.tpfoyer.Mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import tn.esprit.tpfoyer.DTO.ChambreDto;
import tn.esprit.tpfoyer.entities.Chambre;

@Mapper(componentModel ="spring")
public interface ChambreMapper {
    @Mapping(target="numeroChambre",source="numeroChambre")//renomage
    ChambreDto toDto(Chambre chambre);
}
