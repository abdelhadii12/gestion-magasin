    package GT;


    import java.util.ArrayList;

    public class Magasin {
        private String nomMagasin;
        private String proprietaire;
        private String description;
        private Stock stock;
        private ArrayList<Fournisseur> fournisseurs;

        public Magasin(String nomMagasin, String proprietaire, String description) {
            this.nomMagasin = nomMagasin;
            this.proprietaire = proprietaire;
            this.description = description;
            this.stock = new Stock();
            this.fournisseurs = new ArrayList<>();
        }

        public String getNomMagasin() { return nomMagasin; }
        public String getProprietaire() { return proprietaire; }
        public String getDescription() { return description; }
        public Stock getStock() { return stock; }

        public ArrayList<Fournisseur> getFournisseurs() {
            return fournisseurs;
        }

        public void setNomMagasin(String nomMagasin) { this.nomMagasin = nomMagasin; }
        public void setProprietaire(String proprietaire) { this.proprietaire = proprietaire; }
        public void setDescription(String description) { this.description = description; }


        public void affiche() {
            System.out.println("Magasin : " + nomMagasin);
            System.out.println(" Propriétaire : " + proprietaire);
            System.out.println(" Description : " + description);
            stock.affiche();
        }

        @Override
        public String toString() {
            return "Magasin{" +
                    "nomMagasin='" + nomMagasin + '\'' +
                    ", proprietaire='" + proprietaire + '\'' +
                    ", description='" + description + '\'' +
                    ", stock=" + stock +
                    '}';
        }
        public void ajouterFournisseur(Fournisseur f) {
            fournisseurs.add(f);
        }
        public void afficherFournisseurs() {
            if (fournisseurs.isEmpty()) {
                System.out.println("Aucun fournisseur enregistré.");
            } else {
                System.out.println("Liste des fournisseurs :");
                for (Fournisseur f : fournisseurs) {
                    System.out.println("- " + f);
                }
            }
        }
    }

