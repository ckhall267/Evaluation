package ma.projet.evaluationex1.classes;

import jakarta.persistence.*;


@Entity
public class LigneCommandeProduit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int quantite;

        @ManyToOne
        @JoinColumn(name = "produit_id")
        private Produit produit;

        @ManyToOne
        @JoinColumn(name = "commande_id")
        private Commande commande;

        // Getters, Setters, Constructeurs

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public int getQuantite() {
            return quantite;
        }

        public void setQuantite(int quantite) {
            this.quantite = quantite;
        }

        public Produit getProduit() {
            return produit;
        }

        public void setProduit(Produit produit) {
            this.produit = produit;
        }

        public Commande getCommande() {
            return commande;
        }

        public void setCommande(Commande commande) {
            this.commande = commande;
        }
    }

