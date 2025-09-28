package tn.esprit.tpfoyer.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.DTO.ChambreDto;
import tn.esprit.tpfoyer.DTO.ReservationDto;
import tn.esprit.tpfoyer.Mappers.ChambreMapperImpl;
import tn.esprit.tpfoyer.Mappers.ReservationMapper;
import tn.esprit.tpfoyer.entities.Chambre;
import tn.esprit.tpfoyer.entities.Reservation;
import tn.esprit.tpfoyer.repositories.ChambreRepository;
import tn.esprit.tpfoyer.repositories.ReservationRepository;

import java.util.Date;
import java.util.List;
@Service
@AllArgsConstructor
public class ReservationServImp implements IReservationService {
    private final ReservationMapper reservationMapper;
    private final ChambreRepository chambreRepository;
    private final ChambreMapperImpl chambreMapperImpl;
    ReservationRepository reservationRepository;

    @Override
    public List<Reservation> retrieveAllReservation() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation retrieveReservation(String idReservation) {
        return reservationRepository.findById(idReservation).get();
    }

    @Override
    public Reservation addReservation(Reservation r) {
        return reservationRepository.save(r);
    }

    @Override
    public void removeReservation(String idReservation) {
        reservationRepository.deleteById(idReservation);
    }

    @Override
    public Reservation modifyReservation(Reservation reserv) {
        return reservationRepository.save(reserv);
    }

    @Override
    public ReservationDto getReservation(String idReservation) {
        Reservation reservation = reservationRepository.findById(idReservation).orElseThrow(null);
        return reservationMapper.toDto(reservation);
    }

    //@Override
    //public Reservation addReservarionEtChambre(Reservation r) {
        //Chambre chambre=r.getChambre();
       // if(chambre!=null){
        //    chambre=chambreRepository.save(chambre);
         //   r.setChambre(chambre); // Obligatoire (FK dans Reservation)
        //}
       // return reservationRepository.save(r);
    //}

    //Originale d'apres le cours
    @Override
    public Reservation addReservarionEtChambre(Reservation r) {
           return reservationRepository.save(r);
    }

    @Override
    public void affecterReservationEtChambre(String idReservation, Long idChambre) {
        Reservation reservation = reservationRepository.findById(idReservation).get();
        Chambre chambre = chambreRepository.findById(idChambre).get();
        //on set fils dans parents
        reservation.setChambre(chambre);
        chambreRepository.save(chambre);
    }//version correct

    @Override
    public void DesaffecterReservationFromChambre(String idReservation) {
        Reservation reservation = reservationRepository.findById(idReservation).get();
        //on set fils dans parents
        reservation.setChambre(null);
        reservationRepository.save(reservation);

    }

    @Override
    public List<Reservation> findReservationsByIdReservation(String idReservation) {
        return reservationRepository.findReservationsByIdReservation(idReservation);
    }

    @Override
    public List<Reservation> findByAnneeUniversityBetween(Date anneeUniversityAfter, Date anneeUniversityBefore) {
        return reservationRepository.findByAnneeUniversityBetween(anneeUniversityAfter, anneeUniversityBefore);
    }
}
