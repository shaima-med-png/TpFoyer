package tn.esprit.tpfoyer.services;

import tn.esprit.tpfoyer.DTO.UniversiteDto;
import tn.esprit.tpfoyer.entities.Reservation;
import tn.esprit.tpfoyer.entities.Universite;

import java.util.List;

public interface IUniversiteService {
    public List<Universite> retrieveAllUniversite();
    public Universite retrieveUniversite(Long idUniversite);
    public Universite addUniversite(Universite u);
    public void removeUniversite(Long idUniversite);
    public Universite modifyUniversite(Universite uni);
    UniversiteDto getUniversite(Long idUniversite);
}
