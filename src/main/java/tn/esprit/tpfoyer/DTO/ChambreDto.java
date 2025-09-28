package tn.esprit.tpfoyer.DTO;

import lombok.*;
import tn.esprit.tpfoyer.entities.TypeChambre;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ChambreDto {
    long numeroChambre;
    TypeChambre type_ch;
}
