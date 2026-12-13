package tn.esprim.gestionfoyer.services;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprim.gestionfoyer.entities.*;
import tn.esprim.gestionfoyer.repositories.BlocRepository;
import tn.esprim.gestionfoyer.repositories.ChambreRepository;
import tn.esprim.gestionfoyer.repositories.EtudiantRepository;
import tn.esprim.gestionfoyer.repositories.ReservationRepository;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;

@Service
@AllArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    private final ReservationRepository reservationRepository;
    private final ChambreRepository chambreRepository;
    private final BlocRepository blocRepository;
    private final EtudiantRepository etudiantRepository;

    @Override
    public List<Reservation> retrieveAllReservations() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation retrieveReservation(Long reservationId) {
        return reservationRepository.findById(reservationId).orElse(null);
    }

    @Override
    public Reservation addReservation(Reservation r) {
        return reservationRepository.save(r);
    }

    @Override
    public void removeReservation(Long reservationId) {
        reservationRepository.deleteById(reservationId);
    }

    @Override
    public Reservation modifyReservation(Reservation r) {
        return reservationRepository.save(r);
    }

    @Override
    @Transactional
    public Reservation affecterReservationAChambre(Long idReservation, Long idChambre) {
        Reservation reservation = reservationRepository.findById(idReservation)
                .orElseThrow(() -> new EntityNotFoundException("Réservation introuvable : " + idReservation));
        Chambre chambre = chambreRepository.findById(idChambre)
                .orElseThrow(() -> new EntityNotFoundException("Chambre introuvable : " + idChambre));

        List<Reservation> reservations = chambre.getReservations();
        if (reservations == null) {
            reservations = new ArrayList<>();
            chambre.setReservations(reservations);
        }

        boolean dejaAffectee = reservations.stream()
                .anyMatch(r -> Objects.equals(r.getIdReservation(), idReservation));
        if (dejaAffectee) {
            throw new IllegalStateException("La réservation " + idReservation + " est déjà dans cette chambre");
        }

        reservations.add(reservation);
        chambreRepository.save(chambre);
        return reservation;
    }

    @Override
    @Transactional
    public Reservation desaffecterReservationDeChambre(Long idReservation, Long idChambre) {
        Reservation reservation = reservationRepository.findById(idReservation)
                .orElseThrow(() -> new EntityNotFoundException("Réservation introuvable : " + idReservation));
        Chambre chambre = chambreRepository.findById(idChambre)
                .orElseThrow(() -> new EntityNotFoundException("Chambre introuvable : " + idChambre));

        boolean retiree = chambre.getReservations() != null
                && chambre.getReservations().removeIf(r -> Objects.equals(r.getIdReservation(), idReservation));
        if (!retiree) {
            throw new IllegalStateException("La réservation " + idReservation + " n'est pas dans cette chambre");
        }

        chambreRepository.save(chambre);
        return reservation;
    }

    private String calculerAnneUniversitaire(LocalDate date){
        int debut= date.getMonthValue() >=9 ? date.getYear() : date.getYear()-1;
        return debut + "-" + (debut+1);
    }

    @Override
    @Transactional
    public Reservation ajouterReservation(Long idBloc, Long cinEtudiant) {
        Bloc bloc = blocRepository.findById(idBloc)
                .orElseThrow(() -> new EntityNotFoundException("Bloc introuvable : " + idBloc));
        Etudiant etudiant = etudiantRepository.findByCin(cinEtudiant);
        if (etudiant == null) {
            throw new EntityNotFoundException("Etudiant introuvable : " + cinEtudiant);
        }

        final String anneeUniversitaire = calculerAnneUniversitaire(LocalDate.now());
        if (reservationRepository.existsByEtudiants_CinAndAnneUniversitaireAndEsValideTrue(cinEtudiant, anneeUniversitaire)) {
            throw new IllegalStateException("L'étudiant a déjà une réservation valide pour l'année " + anneeUniversitaire);
        }

        List<Chambre> chambres = bloc.getChambres() == null ? List.of() : bloc.getChambres();
        for (Chambre chambre : chambres) {
            // numReservation = numChambre-nomBloc-anneeUniversitaire
            final String numReservation = chambre.getNumeroChambre() + "-" + bloc.getNomBloc() + "-" + anneeUniversitaire;

            Reservation reservation = reservationRepository.findByIdReservation(numReservation).orElse(null);
            long occupants = (reservation != null && reservation.isEsValide()) ? reservation.getEtudiants().size() : 0;
            if (occupants >= capacite(chambre.getTypeC())) {
                continue; // capacité maximale atteinte : on essaie la chambre suivante
            }

            if (reservation == null) {
                reservation = new Reservation();
                reservation.setIdReservation(numReservation);
                reservation.setAnneUniversitaire(anneeUniversitaire);
                reservation.setEtudiants(new HashSet<>());
            }
            reservation.setEsValide(true);
            reservation.getEtudiants().add(etudiant);
            reservation = reservationRepository.save(reservation);

            if (chambre.getReservations() == null) {
                chambre.setReservations(new ArrayList<>());
            }
            boolean dejaDansChambre = chambre.getReservations().stream()
                    .anyMatch(r -> numReservation.equals(r.getIdReservation()));
            if (!dejaDansChambre) {
                chambre.getReservations().add(reservation);
                chambreRepository.save(chambre);
            }
            return reservation;
        }
        throw new IllegalStateException("Aucune chambre disponible dans ce bloc");
    }

    private long capacite(TypeChambre type) {
        return switch (type) {
            case SIMPLE -> 1;
            case DOUBLE -> 2;
            case TRIPLE -> 3;
        };

    }

    @Override
    @Transactional
    public Reservation annulerReservation(Long cinEtudiant) {
        Etudiant etudiant = etudiantRepository.findByCin(cinEtudiant);
        if (etudiant == null) {
            throw new EntityNotFoundException("Etudiant introuvable : " + cinEtudiant);
        }
        String annee = calculerAnneUniversitaire(LocalDate.now());
        Reservation reservation = reservationRepository
                .findByEtudiants_CinAndAnneUniversitaireAndEsValideTrue(cinEtudiant, annee);
        if (reservation == null) {
            throw new EntityNotFoundException("Aucune réservation valide pour l'étudiant : " + cinEtudiant);
        }

        // désaffecter l'étudiant
        reservation.getEtudiants().removeIf(e -> Objects.equals(e.getIdEtudiant(), etudiant.getIdEtudiant()));

        // si plus personne dans la réservation : l'annuler et libérer la chambre
        if (reservation.getEtudiants().isEmpty()) {
            reservation.setEsValide(false);
            Chambre chambre = chambreRepository.findByReservations_IdReservation(reservation.getIdReservation());
            if (chambre != null) {
                chambre.getReservations()
                        .removeIf(r -> Objects.equals(r.getIdReservation(), reservation.getIdReservation()));
                chambreRepository.save(chambre);
            }
        }
        return reservationRepository.save(reservation);
    }

    @Override
    public List<Reservation> getReservationParAnneeUniversitaireEtNomUniversite(Date anneeUniversite, String nomUniversite) {
        LocalDate date = anneeUniversite.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        String annee = calculerAnneUniversitaire(date);
        return reservationRepository.findReservationsParAnneeEtUniversite(annee, nomUniversite);
    }

    @Override
    public List<Chambre> getChambresNonReserveParNomUniversiteEtTypeChambre(String nomUniversite, TypeChambre type) {
        String annee = calculerAnneUniversitaire(LocalDate.now());
        return chambreRepository.findChambresNonReservees(nomUniversite, type, annee);
    }

}