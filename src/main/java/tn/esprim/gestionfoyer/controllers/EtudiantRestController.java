package tn.esprim.gestionfoyer.controllers;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprim.gestionfoyer.dto.EtudiantRequestDto;
import tn.esprim.gestionfoyer.dto.EtudiantResponseDto;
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
    public EtudiantResponseDto retrieveEtudiant(@PathVariable("etudiant-id") Long eId) {
        return etudiantService.retrieveEtudiant(eId);
    }

    @PostMapping("/add-etudiant")
    @ResponseStatus(HttpStatus.CREATED)
    public EtudiantResponseDto addEtudiant(@Valid @RequestBody EtudiantRequestDto e) {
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

    @PostMapping("/affecter-reservation/{etudiant-id}/{reservation-id}")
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