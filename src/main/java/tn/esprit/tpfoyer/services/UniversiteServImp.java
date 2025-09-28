package tn.esprit.tpfoyer.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.DTO.UniversiteDto;
import tn.esprit.tpfoyer.Mappers.UniversityMapper;
import tn.esprit.tpfoyer.entities.Universite;
import tn.esprit.tpfoyer.repositories.ReservationRepository;
import tn.esprit.tpfoyer.repositories.UniversiteRepository;

import java.util.List;
@Service
@AllArgsConstructor
public class UniversiteServImp implements IUniversiteService {
    UniversiteRepository universiteRepository;
    private UniversityMapper universityMapper;
    @Override
    public List<Universite> retrieveAllUniversite() {
        return universiteRepository.findAll();
    }

    @Override
    public Universite retrieveUniversite(Long idUniversite) {
        return universiteRepository.findById(idUniversite).get();
    }

    @Override
    public Universite addUniversite(Universite u) {
        return universiteRepository.save(u);
    }

    @Override
    public void removeUniversite(Long idUniversite) {
            universiteRepository.deleteById(idUniversite);
    }
    @Override
    public Universite modifyUniversite(Universite uni) {
        return universiteRepository.save(uni);
    }

    @Override
    public UniversiteDto getUniversite(Long idUniversite) {
        Universite universite = universiteRepository.findById(idUniversite).orElse(null);
        return universityMapper.toDto(universite);

    }
}
