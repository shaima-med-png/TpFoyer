package tn.esprit.tpfoyer.services;

import tn.esprit.tpfoyer.DTO.EtudiantDto;
import tn.esprit.tpfoyer.entities.Etudiant;
import tn.esprit.tpfoyer.entities.Foyer;
import tn.esprit.tpfoyer.entities.Universite;

import java.util.List;

public interface IEtudiantService {
    public List<Etudiant> retrieveAllEtudiant();
    public Etudiant retrieveEtudiant(Long idEtudiant);
    public Etudiant addEtudiant(Etudiant e);
    public void removeEtudiant(Long idEtudiant);
    public Etudiant modifyEtudiant(Etudiant etudiant);
    EtudiantDto getEtudiant(Long idEtudiant);
    void AssignEtudiantToReservation(Long idEtudiant, String reservationId );
}
