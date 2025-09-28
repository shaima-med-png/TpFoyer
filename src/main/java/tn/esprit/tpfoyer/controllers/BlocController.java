package tn.esprit.tpfoyer.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.DTO.BlocDto;
import tn.esprit.tpfoyer.entities.Bloc;
import tn.esprit.tpfoyer.entities.Chambre;
import tn.esprit.tpfoyer.entities.Reservation;
import tn.esprit.tpfoyer.services.IBlocService;
import tn.esprit.tpfoyer.services.IChambreService;

import java.util.List;
@Tag(name="Gestion Bloc")
@RestController
@AllArgsConstructor
@RequestMapping("/bloc")
public class BlocController {
    IBlocService blocService;
    // http://localhost:8089/tpfoyer/bloc/retrieve-all-bloc
    @Operation(description ="Récupérer tous les bloc de la base de données ")
    @GetMapping("/retrieve-all-blocs")
    public List<Bloc> getBlocs() {
        List<Bloc> listBloc = blocService.retrieveAllBloc();
        return listBloc ;

    }
    // http://localhost:8089/tpfoyer/bloc/retrieve-bloc/8
    @GetMapping("/retrieve-bloc/{bloc-id}")
    public Bloc retrieveBloc(@PathVariable("bloc-id") Long idBloc) {
        Bloc bloc = blocService.retrieveBloc(idBloc);
        return bloc;
    }
    // http://localhost:8089/tpfoyer/bloc/add-bloc
    @PostMapping("/add-bloc")
    public Bloc addBloc(Bloc b) {
        Bloc bloc= blocService.addBloc(b);
        return b;
    }
    // http://localhost:8089/tpfoyer/bloc/remove-bloc/{Bloc-id}
    @DeleteMapping("/remove-bloc/{bloc-id}")
    public void removeBloc(@PathVariable("bloc-id") Long idBloc) {
        blocService.removeBloc(idBloc);
    }
    // http://localhost:8089/tpfoyer/bloc/modify-bloc
    @PutMapping("/modify-bloc")
    public Bloc modifyBloc(@RequestBody Bloc b) {
        Bloc bloc = blocService.modifyBloc(b);
        return bloc;
    }
    @GetMapping("/{id}/bloc")
    public BlocDto getBloc(@PathVariable("id") Long idBloc) {
        return blocService.getBloc(idBloc);
    }

    @PostMapping("/addBlocEtFoyer")
    @ResponseBody
    public Bloc  addBlocEtFoyer(@RequestBody Bloc b) {
        Bloc bloc = blocService.addBlocEtFoyer(b);
        return bloc;
    }

    @PutMapping("/affecterBlocEtFoyer/{idBloc}/{idFoyer}")
    @ResponseBody
    public void affecterBlocEtFoyer(@PathVariable("idBloc")Long idBloc,@PathVariable("idFoyer")Long idFoyer){
        blocService.affecterBlocEtFoyer(idBloc,idFoyer);
    }
    @PutMapping("/desaffecterBlocFromFoyer/{idBloc}")
    @ResponseBody
    public void desaffecterBlocFromFoyer(@PathVariable("idBloc")Long idBloc){
        blocService.desaffecterBlocFromFoyer(idBloc);
    }
}
