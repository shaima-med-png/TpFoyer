package tn.esprit.tpfoyer.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EtudiantDto {
    String nomEt;
    String prenomEt;
    String ecole;
    Date dateNaissance;
}
