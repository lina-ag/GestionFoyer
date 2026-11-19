package tn.esprim.gestionfoyer.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprim.gestionfoyer.entities.Etudiant;
import tn.esprim.gestionfoyer.services.IEtudiantService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/etudiant")
public class EtudiantRestController {

    private final IEtudiantService etudiantService;

    @GetMapping("/retrieve-all-etudiants")
    public List<Etudiant> getEtudiants() {
        return etudiantService.retrieveAllEtudiants();
    }

    @GetMapping("/retrieve-etudiant/{etudiant-id}")
    public Etudiant retrieveEtudiant(@PathVariable("etudiant-id") Long eId) {
        return etudiantService.retrieveEtudiant(eId);
    }

    @PostMapping("/add-etudiant")
    public Etudiant addEtudiant(@RequestBody Etudiant e) {
        return etudiantService.addEtudiant(e);
    }

    @DeleteMapping("/remove-etudiant/{etudiant-id}")
    public void removeEtudiant(@PathVariable("etudiant-id") Long eId) {
        etudiantService.removeEtudiant(eId);
    }

    @PutMapping("/modify-etudiant")
    public Etudiant modifyEtudiant(@RequestBody Etudiant e) {
        return etudiantService.modifyEtudiant(e);
    }
    @PutMapping("/affecter-reservation/{etudiant-id}/{reservation-id}")
    public Etudiant affecterEtudiantAReservation(@PathVariable("etudiant-id") Long idEtudiant,
                                                 @PathVariable("reservation-id") Long idReservation) {
        return etudiantService.affecterEtudiantAReservation(idEtudiant, idReservation);
    }

    @PutMapping("/desaffecter-reservation/{etudiant-id}/{reservation-id}")
    public Etudiant desaffecterEtudiantDeReservation(@PathVariable("etudiant-id") Long idEtudiant,
                                                     @PathVariable("reservation-id") Long idReservation) {
        return etudiantService.desaffecterEtudiantDeReservation(idEtudiant, idReservation);
    }
}