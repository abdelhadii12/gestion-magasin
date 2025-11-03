package GT;

import java.util.ArrayList;
import java.util.Collections;

public class Stock {
    private ArrayList<Article> articles;


    public Stock() {
        this.articles = new ArrayList<>();
    }


    public Stock(Stock s) {
        this.articles = new ArrayList<>(s.articles);
    }


    public void insertion(Article a) {
        for (Article art : articles) {
            if (art.getCode() == a.getCode()) {
                System.out.println("Article déjà existant avec le code " + a.getCode());
                return;
            }
        }
        articles.add(a);
        Collections.sort(articles);
    }


    public float prix(int code) {
        for (Article a : articles) {
            if (a.getCode() == code) return a.getPrix(); // getPrix() doit retourner float
        }
        return 0f; // retourne 0f au lieu de null
    }



    public double vendre(int code, int nbArt) {
        for (Article a : articles) {
            if (a.getCode() == code) {
                if (a.getQtitStock() < nbArt) {
                    System.out.println("Stock insuffisant pour l’article " + code);
                    return 0;
                }
                a.setQtitStock(a.getQtitStock() - nbArt);
                double total = nbArt * a.getPrix();
                System.out.println("Vente réussie : " + nbArt + " x " + a.getNom() + " → Total = " + total);
                return total;
            }
        }
        System.out.println("Article introuvable !");
        return 0;
    }


    public void achat(int code, int nbArt) {
        for (Article a : articles) {
            if (a.getCode() == code) {
                a.setQtitStock(a.getQtitStock() + nbArt);
                System.out.println("Article existant");
                return;
            }
        }
        System.out.println("Article inexistant");
        Article nouveau = new Article(code, "Article " + code, 2, nbArt, null);
        articles.add(nouveau);
        Collections.sort(articles);
    }


    public boolean supprime(int code) {
        for (Article a : articles) {
            if (a.getCode() == code) {
                if (a.getQtitStock() == 0) {
                    articles.remove(a);
                    System.out.println("Article supprimé : " + code);
                    return true;
                } else {
                    System.out.println(" Impossible de supprimer, quantité non nulle !");
                    return false;
                }
            }
        }
        System.out.println(" Article introuvable !");
        return false;
    }


    public void affiche() {
        System.out.println("Contenu du stock :");
        for (Article a : articles) {
            System.out.println(a);
        }
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Stock :\n");
        for (Article a : articles) {
            sb.append(a.toString()).append("\n");
        }
        return sb.toString();
    }
    public ArrayList<Article> getArticles() {
        return articles;
    }

}
