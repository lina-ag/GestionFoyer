package tn.esprim.gestionfoyer.services;

import tn.esprim.gestionfoyer.dto.EtudiantRequestDto;
import tn.esprim.gestionfoyer.dto.EtudiantResponseDto;
import tn.esprim.gestionfoyer.entities.Etudiant;

import java.util.List;

public interface IEtudiantService {
    List<Etudiant> retrieveAllEtudiants();
    EtudiantResponseDto retrieveEtudiant(Long etudiantId);
    EtudiantResponseDto addEtudiant(EtudiantRequestDto dto);
    void removeEtudiant(Long etudiantId);
    Etudiant modifyEtudiant(Etudiant e);
    Etudiant affecterEtudiantAReservation(Long idEtudiant, Long idReservation);
    Etudiant desaffecterEtudiantDeReservation(Long idEtudiant, Long idReservation);

}