package ma.projet.evaluationex1.classes;

import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Temporal(TemporalType.DATE)
    private Date date;

    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL)
    private List<LigneCommandeProduit> lignes;
}
