package tn.esprit.tpfoyer.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.DTO.ReservationDto;
import tn.esprit.tpfoyer.entities.Foyer;
import tn.esprit.tpfoyer.entities.Reservation;
import tn.esprit.tpfoyer.repositories.ReservationRepository;
import tn.esprit.tpfoyer.services.IReservationService;

import java.util.Date;
import java.util.List;
@Tag(name="Gestion Reservation")
@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
public class ReservationController {
    private final ReservationRepository reservationRepository;
    IReservationService reservationService;
    @Operation(description = "Récupérer tous les reservation de la base de données")
    @GetMapping("/retrieve-all-reservation")
    public List<Reservation> getReservations() {
        List<Reservation> listReservation = reservationService.retrieveAllReservation();
        return listReservation;

    }

    @GetMapping("/retrieve-reservation/{reservation-id}")
    public Reservation retrieveReservation(@PathVariable("reservation-id") String idReservation) {
        Reservation reservation= reservationService.retrieveReservation( idReservation);
        return reservation;
    }

    @PostMapping("/add-reservation")
    public Reservation addReservation(Reservation r) {
        Reservation reservation= reservationService.addReservation(r);
        return r ;
    }

    @DeleteMapping("/remove-reservation/{reservation-id}")
    public void removeReservation(@PathVariable("reservation-id") String idReservation) {
        reservationService.removeReservation(idReservation);
    }

    @PutMapping("/modify-reservation")
    public Reservation modifyReservation(@RequestBody Reservation r) {
        Reservation reservation = reservationService.modifyReservation(r);
        return reservation;
    }
    @GetMapping("/{id}")
    public ReservationDto getReservation(@PathVariable("id") String idReservation) {
       return reservationService.getReservation(idReservation);
    }
    @PostMapping("/addChambreEtReservation")
    @ResponseBody
    public Reservation addChambreEtReservation(@RequestBody Reservation r) {
        Reservation reservation= reservationService.addReservarionEtChambre(r);
        return reservation;
    }
    @PutMapping("/affecterReservationAChambre/{idReservation}/{idChambre}")
    @ResponseBody
    public void affecterReservationAChambre(
            @PathVariable("idReservation") String idReservation,
            @PathVariable("idChambre") Long idChambre) {
        reservationService.affecterReservationEtChambre(idReservation, idChambre);
    }
    // http://localhost:8089/kaddem/reservation/desaffecterReservationDeChambre/RES001
    @PutMapping("/desaffecterReservationDeChambre/{idReservation}")
    @ResponseBody
    public void desaffecterReservationDeChambre(
            @PathVariable("idReservation") String idReservation) {
        reservationService.DesaffecterReservationFromChambre(idReservation);
    }
    @GetMapping("/Find_id/{idReservation}")//avec KeyWords
    public List<Reservation> findReservationsByIdReservation(@PathVariable("idReservation") String idReservation) {
        return reservationService.findReservationsByIdReservation(idReservation);
    }
    @GetMapping("/anneeUniversity/{anneeUniversityAfter}")//avec KeyWords
    public List<Reservation> findByAnneeUniversityBetween(@PathVariable("anneeUniversityAfter") Date anneeUniversityAfter, @PathVariable("anneeUniversityBefo") Date anneeUniversityBefore) {
        return reservationService.findByAnneeUniversityBetween(anneeUniversityAfter,anneeUniversityBefore);
    }

}
