package tn.esprim.gestionfoyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprim.gestionfoyer.entities.Reservation;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation,Long> {

    Optional<Reservation> findByIdReservation(String idReservation);

    boolean existsByEtudiants_CinAndAnneUniversitaireAndEsValideTrue(Long cin, String anneUniversitaire);

    Reservation findByEtudiants_CinAndAnneUniversitaireAndEsValideTrue(Long cin, String anneUniversitaire);

    @Query("select r from Universite u join u.foyer f join f.blocs b join b.chambres c join c.reservations r " +
            "where u.nomUniversite = :nomUniversite and r.anneUniversitaire = :annee")
    List<Reservation> findReservationsParAnneeEtUniversite(@Param("annee") String annee,
                                                           @Param("nomUniversite") String nomUniversite);
}