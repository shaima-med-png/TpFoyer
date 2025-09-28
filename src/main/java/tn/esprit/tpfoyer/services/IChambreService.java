package tn.esprit.tpfoyer.services;

import tn.esprit.tpfoyer.DTO.ChambreDto;
import tn.esprit.tpfoyer.entities.Chambre;

import java.util.List;

public interface IChambreService {
    public List<Chambre> retrieveAllChambres();
    public Chambre retrieveChambre(Long idChambre);
    public Chambre addChambre(Chambre c);
    public void removeChambre(Long idChambre);
    public Chambre modifyChambre(Chambre chambre);
    ChambreDto getChambre(Long idChambre);
}
