package tn.esprim.gestionfoyer.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprim.gestionfoyer.entities.Foyer;
import tn.esprim.gestionfoyer.services.IFoyerService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/foyer")
public class FoyerRestController {

    private final IFoyerService foyerService;

    @GetMapping("/retrieve-all-foyers")
    public List<Foyer> getFoyers() {
        return foyerService.retrieveAllFoyers();
    }

    @GetMapping("/retrieve-foyer/{foyer-id}")
    public Foyer retrieveFoyer(@PathVariable("foyer-id") Long fId) {
        return foyerService.retrieveFoyer(fId);
    }

    @PostMapping("/add-foyer")
    public Foyer addFoyer(@RequestBody Foyer f) {
        return foyerService.addFoyer(f);
    }

    @DeleteMapping("/remove-foyer/{foyer-id}")
    public void removeFoyer(@PathVariable("foyer-id") Long fId) {
        foyerService.removeFoyer(fId);
    }

    @PutMapping("/modify-foyer")
    public Foyer modifyFoyer(@RequestBody Foyer f) {
        return foyerService.modifyFoyer(f);
    }

    @PostMapping("/affecter-foyer/{foyer-id}/{universite-id}")
    public Foyer affecterFoyerAUniversite(@PathVariable("foyer-id") Long idFoyer,
                                          @PathVariable("universite-id") Long idUniversite) {
        return foyerService.affecterFoyerAUniversite(idFoyer, idUniversite);
    }

    @PutMapping("/desaffecter-foyer/{foyer-id}/{universite-id}")
    public Foyer desaffecterFoyerDeUniversite(@PathVariable("foyer-id") Long idFoyer,
                                              @PathVariable("universite-id") Long idUniversite) {
        return foyerService.desaffecterFoyerDeUniversite(idFoyer, idUniversite);
    }

    @PostMapping("/add-foyer-universite/{idUniversite}")
    public Foyer ajouterFoyerEtAffecterAUniversite(@RequestBody Foyer foyer,
                                                   @PathVariable("idUniversite") Long idUniversite ){
        return foyerService.ajouterFoyerEtAffecterAUniversite(foyer,idUniversite);
    }
}