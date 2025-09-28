package tn.esprit.tpfoyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.tpfoyer.entities.Reservation;

import java.util.Date;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, String> {
    List<Reservation> findReservationsByIdReservation(String idReservation);
//afficher les reservations qui ont des anneeUniversityBetween(after,before)
    List<Reservation> findByAnneeUniversityBetween(Date anneeUniversityAfter, Date anneeUniversityBefore);
}
