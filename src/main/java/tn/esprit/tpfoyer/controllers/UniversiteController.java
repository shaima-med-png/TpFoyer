package tn.esprit.tpfoyer.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springdoc.core.service.OperationService;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.DTO.FoyerDto;
import tn.esprit.tpfoyer.DTO.UniversiteDto;
import tn.esprit.tpfoyer.entities.Reservation;
import tn.esprit.tpfoyer.entities.Universite;
import tn.esprit.tpfoyer.services.IReservationService;
import tn.esprit.tpfoyer.services.IUniversiteService;

import java.util.List;
@Tag(name="Gestion Universite")
@RestController
@AllArgsConstructor
@RequestMapping("/university")
public class UniversiteController {
    private final OperationService operationBuilder;
    IUniversiteService universiteService;
    @Operation(description = "Récupérer tous les universite de la base de données")
    @GetMapping("/retrieve-all-university")
    public List<Universite> getUniversity() {
        List<Universite> listUniversite = universiteService.retrieveAllUniversite();
        return listUniversite;

    }

    @GetMapping("/retrieve-universite/{universite-id}")
    public Universite retrieveUniversite(@PathVariable("universite-id") Long universiteId) {
        Universite universite= universiteService.retrieveUniversite(universiteId);
        return universite;
    }

    @PostMapping("/add-universite")
    public Universite addUniversite(Universite u) {
        Universite universite = universiteService.addUniversite(u);
        return u;
    }

    @DeleteMapping("/remove-reservation/{universite-id}")
    public void removeUniversite(@PathVariable("universite-id") Long idUniversite) {
        universiteService.removeUniversite(idUniversite);
    }

    @PutMapping("/modify-University")
    public Universite modifyUniversite(@RequestBody Universite u) {
        Universite universite= universiteService.modifyUniversite(u);
        return universite;
    }
    @GetMapping("/{id}")
    public UniversiteDto getUniversity(@PathVariable("id") Long  idUniversite) {
        return universiteService.getUniversite( idUniversite);

    }
}