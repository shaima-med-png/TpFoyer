package tn.esprit.tpfoyer.services;

import lombok.AllArgsConstructor;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.DTO.FoyerDto;
import tn.esprit.tpfoyer.Mappers.FoyerMapper;
import tn.esprit.tpfoyer.entities.Foyer;
import tn.esprit.tpfoyer.repositories.FoyerRepository;

import java.util.List;
@Service
@AllArgsConstructor
public class FoyerServImp implements IFoyerService{
    FoyerRepository foyerRepository;
    private FoyerMapper foyerMapper;

    @Override
    public List<Foyer> retrieveAllFoyer() {
        return foyerRepository.findAll();
    }

    @Override
    public Foyer retrieveFoyer(Long idFoyer) {
        return foyerRepository.findById(idFoyer).get();
    }

    @Override
    public Foyer addFoyer(Foyer f) {
        return foyerRepository.save(f);
    }

    @Override
    public void removeFoyer(Long idFoyer) {
        foyerRepository.deleteById(idFoyer);
    }

    @Override
    public Foyer modifyFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }

    @Override
    public FoyerDto getFoyer(Long idFoyer) {
        Foyer foyer = foyerRepository.findById(idFoyer).orElse(null);
        return foyerMapper.toDto(foyer);
    }

    @Override
    public Foyer addFoyerAndUniversityAndAssign(Foyer foyer) {
        return foyerRepository.save(foyer);
    }
}
