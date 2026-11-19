package tn.esprim.gestionfoyer.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprim.gestionfoyer.entities.Reservation;
import tn.esprim.gestionfoyer.services.IReservationService;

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
    @PutMapping("/affecter-reservation/{reservation-id}/{chambre-id}")
    public Reservation affecterReservationAChambre(@PathVariable("reservation-id") Long idReservation,
                                                   @PathVariable("chambre-id") Long idChambre) {
        return reservationService.affecterReservationAChambre(idReservation, idChambre);
    }

    @PutMapping("/desaffecter-reservation/{reservation-id}/{chambre-id}")
    public Reservation desaffecterReservationDeChambre(@PathVariable("reservation-id") Long idReservation,
                                                       @PathVariable("chambre-id") Long idChambre) {
        return reservationService.desaffecterReservationDeChambre(idReservation, idChambre);
    }
}