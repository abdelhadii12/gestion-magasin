package GT;

public class Fournisseur_etranger extends Fournisseur {
    String pays;
    String devis;
    double coursChange;


    public Fournisseur_etranger(int id, String raisonSociale, String adresse, String matriculeFiscale, double chiffreAffaire, String groupe, String pays, String devis, double coursChange) {
        super(id, raisonSociale, adresse, matriculeFiscale, chiffreAffaire, groupe);
        this.pays = pays;
        this.devis = devis;
        this.coursChange = coursChange;
    }

    public double get_ca_en_euro(){
      return getChiffreAffaire()* coursChange  ;
    }

    @Override
    public String toString() {
        return "fournisseur_etranger{" +
                "Pays='" + pays + '\'' +
                ", Devis='" + devis + '\'' +
                ", CoursChange=" + coursChange +
                '}';
    }

    public String getPays() {
        return pays;
    }

    public void setPays(String pays) {
        this.pays = pays;
    }

    public String getDevis() {
        return devis;
    }

    public void setDevis(String devis) {
        this.devis = devis;
    }

    public double getCoursChange() {
        return coursChange;
    }

    public void setCoursChange(double coursChange) {
        this.coursChange = coursChange;
    }
}


