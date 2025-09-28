package tn.esprit.tpfoyer.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.models.annotations.OpenAPI30;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.DTO.EtudiantDto;
import tn.esprit.tpfoyer.entities.Bloc;
import tn.esprit.tpfoyer.entities.Etudiant;
import tn.esprit.tpfoyer.services.IEtudiantService;

import java.util.List;
@Tag(name="Gestion Etudiant")
@RestController
@AllArgsConstructor
@RequestMapping("/etudiant")

public class EtudiantController
{
        IEtudiantService etudiantService;
        // http://localhost:8089/tpfoyer/bloc/retrieve-all-bloc
        @Operation(description="récupérer tous les etudiants de la base de données")
        @GetMapping("/retrieve-all-etudiant")
        public List<Etudiant> getEtudiants() {
            List<Etudiant> listEtudiant = etudiantService.retrieveAllEtudiant();
            return listEtudiant;

        }
        // http://localhost:8089/tpfoyer/bloc/retrieve-bloc/8
        @GetMapping("/retrieve-etudiant/{etudiant-id}")
        public Etudiant retrieveEtudiant(@PathVariable("etudiant-id") Long idEtudiant) {
            Etudiant etudiant= etudiantService.retrieveEtudiant(idEtudiant);
            return etudiant;
        }
        // http://localhost:8089/tpfoyer/bloc/add-bloc
        @PostMapping("/add-etudiant")
        public Etudiant addEtudiant(Etudiant e) {
            Etudiant etudiant= etudiantService.addEtudiant(e);
            return e ;
        }
        // http://localhost:8089/tpfoyer/bloc/remove-bloc/{Bloc-id}
        @DeleteMapping("/remove-etudiant/{etudiant-id}")
        public void removeEtudiant(@PathVariable("etudiant-id") Long idEtudiant) {
            etudiantService.removeEtudiant(idEtudiant);
        }
        // http://localhost:8089/tpfoyer/bloc/bloc-chambre
        @PutMapping("/modify-etudiant")
        public Etudiant modifyBloc(@RequestBody Etudiant e) {
            Etudiant etudiant = etudiantService.modifyEtudiant(e);
            return etudiant;
        }
        @GetMapping("/{id}")
          public EtudiantDto getEtudiant(@PathVariable("id") Long idEtudiant) {
            return etudiantService.getEtudiant(idEtudiant);

        }


}
