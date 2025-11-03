package GT;

public class Article implements Comparable<Article> {
    private int code;
    private String nom;
    private float prix;
    private int qtitStock;
    private Fournisseur fournisseur;

    public Article(int code,String nom, float prix, int qtitStock, Fournisseur fournisseur) {
        this.code = code;
        this.nom = nom;
        this.prix = prix;
        this.qtitStock = qtitStock;
        this.fournisseur = fournisseur;
    }
    public Article(int code, float prix, int qtitStock, String nom) {
        this.code = code;
        this.prix = prix;
        this.qtitStock = qtitStock;
        this.nom = nom;
    }
    public Article(Article a){
        this.code = a.code;
        this.nom = a.nom;
        this.prix= a.prix;
        this.qtitStock= a.qtitStock;
        this.fournisseur = a.fournisseur;
    }

    public int getCode() { return code; }
    public float getPrix() { return prix; }
    public int getQtitStock() { return qtitStock; }
    public String getNom() {return nom;}
    public void setNom(String nom) {this.nom = nom;}
    public void setCode(int code) { this.code = code; }
    public void setPrix(float prix) { this.prix = prix; }
    public void setQtitStock(int qtitStock) { this.qtitStock = qtitStock; }

    public Fournisseur getFournisseur() {return fournisseur;}
    public void setFournisseur(Fournisseur fournisseur) {this.fournisseur = fournisseur;}

    @Override
    public String toString(){
        return "Code:"+ code +", Nom :"+ nom+",Prix"+ prix +", Quantité:" + qtitStock+"Fournisseur:" + fournisseur;
    }
    @Override
    public int compareTo(Article a) {
        return Integer.compare(this.code, a.code);
    }
    public void Affiche(){
        System.out.println("Article: "+ this);
    }

    public double calculerPrix() {
        if (fournisseur instanceof Fournisseur_etranger) {
            Fournisseur_etranger fe = (Fournisseur_etranger) fournisseur;
            return prix * fe.getCoursChange();
        } else {
            return prix;
        }
    }

}
