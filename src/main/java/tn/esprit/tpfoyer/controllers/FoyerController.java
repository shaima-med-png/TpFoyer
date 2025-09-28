package tn.esprit.tpfoyer.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.DTO.EtudiantDto;
import tn.esprit.tpfoyer.DTO.FoyerDto;
import tn.esprit.tpfoyer.entities.Etudiant;
import tn.esprit.tpfoyer.entities.Foyer;
import tn.esprit.tpfoyer.services.IFoyerService;

import java.util.List;
@Tag(name ="Gestion Foyer")
@RestController
@AllArgsConstructor
@RequestMapping("/foyer")
public class FoyerController {
    IFoyerService foyerService;
    @Operation(description = "récupérer tous les foyers de la base de données")
    @GetMapping("/retrieve-all-foyer")
    public List<Foyer> getFoyers() {
        List<Foyer> listFoyer = foyerService.retrieveAllFoyer();
        return listFoyer;

    }

    @GetMapping("/retrieve-foyer/{foyer-id}")
    public Foyer retrieveFoyer(@PathVariable("foyer-id") Long idFoyer) {
        Foyer foyer= foyerService.retrieveFoyer(idFoyer);
        return foyer;
    }

    @PostMapping("/add-foyer")
    public Foyer addFoyer(Foyer f) {
        Foyer foyer= foyerService.addFoyer(f);
        return f ;
    }

    @DeleteMapping("/remove-foyer/{foyer-id}")
    public void removeFoyer(@PathVariable("foyer-id") Long idFoyer) {
        foyerService.removeFoyer(idFoyer);
    }

    @PutMapping("/modify-foyer")
    public Foyer modifyFoyer(@RequestBody Foyer f) {
        Foyer foyer = foyerService.modifyFoyer(f);
        return foyer;
    }
    @GetMapping("/{id}")
    public FoyerDto getFoyer(@PathVariable("id") Long idFoyer) {
        return foyerService.getFoyer(idFoyer);

    }
    @PostMapping("/ajouter-foyer-et-University")
    public Foyer addFoyerAndUniversityAndAssign(@RequestBody Foyer f) {
        Foyer foyer = foyerService.addFoyerAndUniversityAndAssign(f);
        return foyer;
    }

}
