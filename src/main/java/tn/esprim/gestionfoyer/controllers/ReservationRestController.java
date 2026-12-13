package tn.esprim.gestionfoyer.controllers;

import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprim.gestionfoyer.entities.Chambre;
import tn.esprim.gestionfoyer.entities.Reservation;
import tn.esprim.gestionfoyer.entities.TypeChambre;
import tn.esprim.gestionfoyer.services.IReservationService;

import java.util.Date;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
public class ReservationRestController {

    private final IReservationService reservationService;

    @GetMapping("/retrieve-all-reservations")
    public List<Reservation> getReservations() {
        return reservationService.retrieveAllReservations();
    }

    @GetMapping("/retrieve-reservation/{reservation-id}")
    public Reservation retrieveReservation(@PathVariable("reservation-id") Long rId) {
        return reservationService.retrieveReservation(rId);
    }

    @PostMapping("/add-reservation")
    public Reservation addReservation(@RequestBody Reservation r) {
        return reservationService.addReservation(r);
    }

    @DeleteMapping("/remove-reservation/{reservation-id}")
    public void removeReservation(@PathVariable("reservation-id") Long rId) {
        reservationService.removeReservation(rId);
    }

    @PutMapping("/modify-reservation")
    public Reservation modifyReservation(@RequestBody Reservation r) {
        return reservationService.modifyReservation(r);
    }

    @PostMapping("/affecter-reservation/{reservation-id}/{chambre-id}")
    public Reservation affecterReservationAChambre(@PathVariable("reservation-id") Long idReservation,
                                                   @PathVariable("chambre-id") Long idChambre) {
        return reservationService.affecterReservationAChambre(idReservation, idChambre);
    }

    @PutMapping("/desaffecter-reservation/{reservation-id}/{chambre-id}")
    public Reservation desaffecterReservationDeChambre(@PathVariable("reservation-id") Long idReservation,
                                                       @PathVariable("chambre-id") Long idChambre) {
        return reservationService.desaffecterReservationDeChambre(idReservation, idChambre);
    }

    @PostMapping("/ajouter-reservation/{bloc-id}/{cin}")
    public Reservation ajouterReservation(@PathVariable("bloc-id") Long idBloc,
                                          @PathVariable("cin") Long cinEtudiant) {
        return reservationService.ajouterReservation(idBloc, cinEtudiant);
    }

    @PutMapping("/annuler-reservation/{cin}")
    public Reservation annulerReservation(@PathVariable("cin") Long cinEtudiant) {
        return reservationService.annulerReservation(cinEtudiant);
    }

    @GetMapping("/reservations-annee-universite/{annee-universite}/{nom-universite}")
    public List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(
            @PathVariable("annee-universite") @DateTimeFormat(pattern = "yyyy-MM-dd") Date anneeUniversite,
            @PathVariable("nom-universite") String nomUniversite) {
        return reservationService.getReservationParAnneeUniversitaireEtNomUniversite(anneeUniversite, nomUniversite);
    }

    @GetMapping("/chambres-non-reservees/{nom-universite}/{type}")
    public List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(
            @PathVariable("nom-universite") String nomUniversite,
            @PathVariable("type") TypeChambre type) {
        return reservationService.getChambresNonReserveParNomUniversiteEtTypeChambre(nomUniversite, type);
    }
}