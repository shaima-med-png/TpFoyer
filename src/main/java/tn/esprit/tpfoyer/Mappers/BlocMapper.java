package tn.esprit.tpfoyer.Mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.tpfoyer.DTO.BlocDto;
import tn.esprit.tpfoyer.entities.Bloc;

@Mapper(componentModel ="spring")
public interface BlocMapper {
    @Mapping(target="nomBloc",source ="nomBloc")
    BlocDto toDto(Bloc bloc);
}
