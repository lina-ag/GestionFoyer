package tn.esprim.gestionfoyer.services;

import tn.esprim.gestionfoyer.entities.Foyer;

import java.util.List;

public interface IFoyerService {
    List<Foyer> retrieveAllFoyers();
    Foyer retrieveFoyer(Long foyerId);
    Foyer addFoyer(Foyer f);
    void removeFoyer(Long foyerId);
    Foyer modifyFoyer(Foyer f);
    Foyer affecterFoyerAUniversite(Long idFoyer, Long idUniversite);
    Foyer desaffecterFoyerDeUniversite(Long idFoyer, Long idUniversite);
    Foyer ajouterFoyerEtAffecterAUniversite(Foyer foyer, Long idUniversite);
}