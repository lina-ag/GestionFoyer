package tn.esprim.gestionfoyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprim.gestionfoyer.entities.Chambre;
import tn.esprim.gestionfoyer.entities.TypeChambre;

import java.util.List;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre,Long> {
    List<Chambre> findAllByNumeroChambreIn(List<Long> numChambres);

    Chambre findByReservations_IdReservation(String idReservation);

    @Query("select c from Universite u join u.foyer f join f.blocs b join b.chambres c " +
            "where u.nomUniversite = :nomUniversite and c.TypeC = :type " +
            "and c.idChambre not in (select c2.idChambre from Chambre c2 join c2.reservations r " +
            "where r.anneUniversitaire = :annee and r.esValide = true)")
    List<Chambre> findChambresNonReservees(@Param("nomUniversite") String nomUniversite,
                                           @Param("type") TypeChambre type,
                                           @Param("annee") String annee);
}