package tn.esprit.tpfoyer.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import tn.esprit.tpfoyer.DTO.ChambreDto;
import tn.esprit.tpfoyer.Mappers.ChambreMapper;
import tn.esprit.tpfoyer.entities.Chambre;
import tn.esprit.tpfoyer.repositories.ChambreRepository;

import java.util.List;
@Service
@AllArgsConstructor

public class ChambreServImp implements IChambreService {
    ChambreRepository chambreRepository;
    private ChambreMapper chambreMapper;

    @Override
    public List<Chambre> retrieveAllChambres() {
        return chambreRepository.findAll();
    }

    @Override
    public Chambre retrieveChambre(Long idChambre) {
        return chambreRepository.findById(idChambre).get();
    }

    @Override
    public Chambre addChambre(Chambre c) {
        return chambreRepository.save(c);
    }

    @Override
    public void removeChambre(Long idChambre) {
        chambreRepository.deleteById(idChambre);

    }

    @Override
    public Chambre modifyChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public ChambreDto getChambre(Long idChambre) {
        Chambre chambre = chambreRepository.findById(idChambre).orElseThrow(null);
        return chambreMapper.toDto(chambre);
    }


}
