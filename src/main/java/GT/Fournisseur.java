package GT;

public class Fournisseur {
    private int id;
    private String RaisonSocial;
    private String Adresse;
    private String MatriculeFiscale;
    private double ChiffreAffaire;
    private String Groupe;


public Fournisseur(){
    this.id =0;
    this.RaisonSocial = null;
    this.Adresse = null;
    this.MatriculeFiscale = null;
    this.ChiffreAffaire = 0;
    this.Groupe = null;

}
public Fournisseur(int id, String raisonSociale, String adresse, String matriculeFiscale, double chiffreAffaire, String groupe) {
    try{
        if(id<=0)
            throw new Exception("Erreur : id doit être > 0 !");
        if(chiffreAffaire<1000)
            throw new Exception("Erreur : chiffre d’affaire doit être ≥ 1000 !");
        this.id = id;
        this.RaisonSocial = raisonSociale;
        this.Adresse = adresse;
        this.MatriculeFiscale = matriculeFiscale;
        this.ChiffreAffaire = chiffreAffaire;
        this.Groupe = groupe;
    }catch (Exception e){
        System.out.println(e.getMessage());
    }
}
public Fournisseur(Fournisseur f){
    this.id = f.id;
    this.RaisonSocial =f.RaisonSocial;
    this.Adresse = f.Adresse;
    this.MatriculeFiscale= f.MatriculeFiscale;
    this.ChiffreAffaire= f.ChiffreAffaire;
    this.Groupe= f.Groupe;
}
public Fournisseur fussionFour(Fournisseur B){
    try{
        if(!this.MatriculeFiscale.equals(B.MatriculeFiscale))
            throw new Exception("Fusion impossible : matricules fiscales différentes !");
        if(!this.Groupe.equals(B.Groupe))
            throw new Exception("Fusion impossible : groupes différents !");
        // Création du fournisseur
        Fournisseur fournisseur2 = new Fournisseur();
        fournisseur2.id= this.id *10000 + B.id;
        fournisseur2.RaisonSocial= this.Groupe;
        fournisseur2.ChiffreAffaire= this.ChiffreAffaire+B.ChiffreAffaire;
        fournisseur2.MatriculeFiscale=this.MatriculeFiscale;
        fournisseur2.Groupe= this.Groupe;
        fournisseur2.Adresse=this.Adresse;

        return fournisseur2;

    }
    catch (Exception e){
        System.out.println(e.getMessage());
        return null;
    }
}
    @Override
    public String toString() {
        return "Fournisseur{" +
                "id=" + id +
                ", RaisonSocial='" + RaisonSocial + '\'' +
                ", Adresse='" + Adresse + '\'' +
                ", MatriculeFiscale='" + MatriculeFiscale + '\'' +
                ", ChiffreAffaire=" + ChiffreAffaire +
                ", Groupe='" + Groupe + '\'' +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRaisonSocial() {
        return RaisonSocial;
    }

    public void setRaisonSocial(String raisonSocial) {
        RaisonSocial = raisonSocial;
    }

    public String getAdresse() {
        return Adresse;
    }

    public void setAdresse(String adresse) {
        Adresse = adresse;
    }

    public String getMatriculeFiscale() {
        return MatriculeFiscale;
    }

    public void setMatriculeFiscale(String matriculeFiscale) {
        MatriculeFiscale = matriculeFiscale;
    }

    public double getChiffreAffaire() {
        return ChiffreAffaire;
    }

    public void setChiffreAffaire(double chiffreAffaire) {
        ChiffreAffaire = chiffreAffaire;
    }

    public String getGroupe() {
        return Groupe;
    }

    public void setGroupe(String groupe) {
        Groupe = groupe;
    }
}