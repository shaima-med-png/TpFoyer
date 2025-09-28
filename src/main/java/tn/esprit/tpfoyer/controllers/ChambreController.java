package tn.esprit.tpfoyer.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.DTO.ChambreDto;
import tn.esprit.tpfoyer.DTO.EtudiantDto;
import tn.esprit.tpfoyer.entities.Chambre;
import tn.esprit.tpfoyer.services.IChambreService;

import java.util.List;
@Tag(name="Gestion Chambre")
@RestController
@AllArgsConstructor
@RequestMapping("/chambre")

public class ChambreController {
    IChambreService chambreService;

    // http://localhost:8089/Foyer/chambre/retrieve-all-chambres
    @Operation(description = "récupérer toutes les chambres de la base de données")
    @GetMapping("/retrieve-all-chambres")
    public List<Chambre> getChambres() {
        return chambreService.retrieveAllChambres();

    }
        // http://localhost:8089/Foyer/chambre/retrieve-chambre/8
        @GetMapping("/retrieve-chambre/{chambre-id}")
        public Chambre retrieveChambre(@PathVariable("chambre-id") Long idChambre) {
            Chambre chambre = chambreService.retrieveChambre(idChambre);
            return chambre;
        }
    // http://localhost:8089/Foyer/chambre/add-chambre
    @PostMapping("/add-chambre")
    public Chambre addChambre(Chambre c) {
        Chambre chambre = chambreService.addChambre(c);
        return chambre;
    }
    // http://localhost:8089/Foyer/chambre/remove-chambre/{chambre-id}
    @DeleteMapping("/remove-chambre/{chambre-id}")
    public void removeChambre(@PathVariable("chambre-id") Long idChambre) {
        chambreService.removeChambre(idChambre);
    }
    // http://localhost:8089/Foyer/chambre/modify-chambre
    @PutMapping("/modify-chambre")
    public Chambre modifyChambre(@RequestBody Chambre c) {
        Chambre chambre = chambreService.modifyChambre(c);
        return chambre;
    }
    @GetMapping("/{id}")
    public ChambreDto GetChambre(@PathVariable("id") Long idChambre) {//on travaille sure ChambreDto
        return chambreService.getChambre(idChambre);
    }


}
