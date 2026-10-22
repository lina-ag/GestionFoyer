package tn.esprim.gestionfoyer.entities;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.Set;

@Data
@Entity
public class Reservation implements Serializable {
    @Id
    private String idReservation;
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date anneeUniversitaire;
    @ManyToMany(cascade = CascadeType.ALL)
    private Set<Etudiant> etudiants;
    public Date getAnneeUniversitaire() {
        return anneeUniversitaire;
    }

    public void setAnneeUniversitaire(Date anneeUniversitaire) {
        this.anneeUniversitaire = anneeUniversitaire;
    }

    public boolean isEstValide() {
        return estValide;
    }

    public void setEstValide(boolean estValide) {
        this.estValide = estValide;
    }

    private boolean estValide;
}
