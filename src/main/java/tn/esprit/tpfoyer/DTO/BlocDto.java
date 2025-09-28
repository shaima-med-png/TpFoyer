package tn.esprit.tpfoyer.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.tpfoyer.entities.Bloc;
import tn.esprit.tpfoyer.repositories.BlocRepository;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BlocDto {
    String nomBloc;
    long capacityBloc;


}
