package tn.esprim.gestionfoyer.entities;
import jakarta.persistence.*;
import lombok.Data;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import java.io.Serializable;
import java.util.List;

@Data
@Entity
public class Foyer implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idFoyer;
    private String nomFoyer;
    private Long capaciteFoyer;
    @OneToOne(mappedBy = "foyer")
    private Universite universite;
    @OneToMany (cascade = CascadeType.ALL,mappedBy = "foyer")
    private List<Bloc> blocs ;


}
