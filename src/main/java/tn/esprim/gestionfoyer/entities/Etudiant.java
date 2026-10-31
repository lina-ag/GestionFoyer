package tn.esprim.gestionfoyer.entities;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.ManyToMany;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Data
@Entity
public class Etudiant implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEtudiant;
    private String nomEt;
    private String prenomEt;
    private Long cin;
    private String ecole;
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date dateNaissance;
    @ManyToMany(mappedBy = "etudiants",cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    private List<Reservation> reservations ;


}
