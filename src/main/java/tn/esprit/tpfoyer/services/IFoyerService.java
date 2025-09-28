package tn.esprit.tpfoyer.services;

import tn.esprit.tpfoyer.DTO.FoyerDto;
import tn.esprit.tpfoyer.entities.Etudiant;
import tn.esprit.tpfoyer.entities.Foyer;

import java.util.List;

public interface IFoyerService {
    public List<Foyer> retrieveAllFoyer();
    public Foyer retrieveFoyer(Long idFoyer);
    public Foyer addFoyer(Foyer f);
    public void removeFoyer(Long idFoyer);
    public Foyer modifyFoyer(Foyer foyer);
    FoyerDto getFoyer(Long idFoyer);
    Foyer addFoyerAndUniversityAndAssign(Foyer foyer);
}
