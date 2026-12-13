package tn.esprim.gestionfoyer.services;

import tn.esprim.gestionfoyer.entities.Chambre;
import tn.esprim.gestionfoyer.entities.Reservation;
import tn.esprim.gestionfoyer.entities.TypeChambre;

import java.util.Date;
import java.util.List;

public interface IReservationService {
    List<Reservation> retrieveAllReservations();
    Reservation retrieveReservation(Long reservationId);
    Reservation addReservation(Reservation reservation);
    void removeReservation(Long reservationId);
    Reservation modifyReservation(Reservation reservation);
    Reservation affecterReservationAChambre(Long idReservation, Long idChambre);
    Reservation desaffecterReservationDeChambre(Long idReservation, Long idChambre);
    Reservation ajouterReservation(Long idBloc, Long cinEtudiant);
    Reservation annulerReservation(Long cinEtudiant);
    List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(Date anneeUniversite, String nomUniversite);
    List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(String nomUniversite, TypeChambre type);
}