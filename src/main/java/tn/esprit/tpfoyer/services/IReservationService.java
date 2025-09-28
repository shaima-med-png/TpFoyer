package tn.esprit.tpfoyer.services;

import tn.esprit.tpfoyer.DTO.ReservationDto;
import tn.esprit.tpfoyer.entities.Etudiant;
import tn.esprit.tpfoyer.entities.Reservation;

import java.util.Date;
import java.util.List;

public interface IReservationService {
    public List<Reservation> retrieveAllReservation();
    public Reservation retrieveReservation(String idReservation);
    public Reservation addReservation(Reservation r);
    public void removeReservation(String idReservation);
    public Reservation modifyReservation(Reservation reserv);
    ReservationDto getReservation(String idReservation);
    Reservation addReservarionEtChambre(Reservation r);
    void affecterReservationEtChambre(String idReservation, Long idChambre);
    void DesaffecterReservationFromChambre(String idReservation);
//Avec Keywords
    List<Reservation> findReservationsByIdReservation(String idReservation);
    List<Reservation> findByAnneeUniversityBetween(Date anneeUniversityAfter, Date anneeUniversityBefore);
}
