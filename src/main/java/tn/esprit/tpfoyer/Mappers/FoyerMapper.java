package tn.esprit.tpfoyer.Mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.tpfoyer.DTO.EtudiantDto;
import tn.esprit.tpfoyer.DTO.FoyerDto;
import tn.esprit.tpfoyer.entities.Etudiant;
import tn.esprit.tpfoyer.entities.Foyer;

@Mapper (componentModel = "spring")
public interface FoyerMapper {
    @Mapping(target="nomFoyer",source="nomFoyer")
    FoyerDto toDto(Foyer foyer);
}
