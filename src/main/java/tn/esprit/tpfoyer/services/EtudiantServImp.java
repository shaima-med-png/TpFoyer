package tn.esprit.tpfoyer.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.DTO.EtudiantDto;
import tn.esprit.tpfoyer.Mappers.EtudiantMapper;
import tn.esprit.tpfoyer.entities.Bloc;
import tn.esprit.tpfoyer.entities.Etudiant;
import tn.esprit.tpfoyer.entities.Reservation;
import tn.esprit.tpfoyer.entities.Universite;
import tn.esprit.tpfoyer.repositories.BlocRepository;
import tn.esprit.tpfoyer.repositories.EtudiantRepository;
import tn.esprit.tpfoyer.repositories.ReservationRepository;
import tn.esprit.tpfoyer.repositories.UniversiteRepository;

import java.util.List;
@Service
@AllArgsConstructor
public class EtudiantServImp implements IEtudiantService{
    private final ReservationRepository reservationRepository;
    EtudiantRepository etudiantRepository;
  private EtudiantMapper etudiantMapper;

    @Override
    public List<Etudiant> retrieveAllEtudiant() {
        return etudiantRepository.findAll();
    }

    @Override
    public Etudiant retrieveEtudiant(Long idEtudiant) {
        return etudiantRepository.findById(idEtudiant).get();
    }

    @Override
    public Etudiant addEtudiant(Etudiant e) {
        return etudiantRepository.save(e);
    }

    @Override
    public void removeEtudiant(Long idEtudiant) {
        etudiantRepository.deleteById(idEtudiant);
    }

    @Override
    public Etudiant modifyEtudiant(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    @Override
    public EtudiantDto getEtudiant(Long idEtudiant) {
        Etudiant etudiant = etudiantRepository.findById(idEtudiant).orElse(null);
        return etudiantMapper.toDto(etudiant);
    }

    @Override
    public void AssignEtudiantToReservation(Long idEtudiant, String reservationId) {
        Etudiant etudiant = etudiantRepository.findById(idEtudiant).get();
        Reservation reservation = reservationRepository.findById(reservationId).get();
    }


}
