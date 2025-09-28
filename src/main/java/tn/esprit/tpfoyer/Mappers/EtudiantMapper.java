package tn.esprit.tpfoyer.Mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import tn.esprit.tpfoyer.DTO.EtudiantDto;
import tn.esprit.tpfoyer.entities.Etudiant;

import javax.swing.*;

@Mapper(componentModel = "spring")
public interface EtudiantMapper {
    @Mapping(target="prenomEt",source="prenomEt")
    EtudiantDto toDto(Etudiant etudiant);
}
