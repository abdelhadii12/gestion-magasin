

import GT.Article;
import GT.Fournisseur;
import GT.Fournisseur_etranger;
import GT.Magasin;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Main {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            Magasin m1 = new Magasin("TechShop", "Abdelhadi Alioui", "Magasin d’électronique");
            int choix;
            try {
                File articlesFile = new File("articles.txt");
                File fournisseursFile = new File("fournisseurs.txt");

                if (articlesFile.createNewFile()) {
                    System.out.println(" Fichier créé : " + articlesFile.getName());
                } else {
                    System.out.println(" Le fichier " + articlesFile.getName() + " existe déjà.");
                }

                if (fournisseursFile.createNewFile()) {
                    System.out.println(" Fichier créé : " + fournisseursFile.getName());
                } else {
                    System.out.println(" Le fichier " + fournisseursFile.getName() + " existe déjà.");
                }

            } catch (IOException e) {
                System.out.println(" Une erreur est survenue : " + e.getMessage());
            }
            // Chargement des données depuis les fichiers
            try (Scanner artReader = new Scanner(new File("articles.txt"))) {
                while (artReader.hasNextLine()) {
                    String ligne = artReader.nextLine();
                    String[] parts = ligne.split(";");
                    if (parts.length >= 4) {
                        int code = Integer.parseInt(parts[0]);
                        String nom = parts[1];
                        float prix = Float.parseFloat(parts[2]);
                        int quantite = Integer.parseInt(parts[3]);
                        Article a = new Article(code, nom, prix, quantite, null);
                        m1.getStock().insertion(a);
                    }
                }
                System.out.println(" Articles chargés depuis articles.txt !");
            } catch (IOException e) {
                System.out.println(" Aucun article à charger ou erreur de lecture : " + e.getMessage());
            }

            // Charger les fournisseurs
            try {
                File fournisseursFile = new File("fournisseurs.txt");
                if (fournisseursFile.exists()) {
                    Scanner lecteur = new Scanner(fournisseursFile);
                    while (lecteur.hasNextLine()) {
                        String ligne = lecteur.nextLine();
                        // Format attendu : id;RaisonSocial;Adresse;MatriculeFiscale;ChiffreAffaire;Groupe
                        String[] data = ligne.split(";");
                        if (data.length == 6) {
                            int id = Integer.parseInt(data[0]);
                            String raison = data[1];
                            String adresse = data[2];
                            String matricule = data[3];
                            double ca = Double.parseDouble(data[4]);
                            String groupe = data[5];

                            Fournisseur f = new Fournisseur(id, raison, adresse, matricule, ca, groupe);
                            m1.ajouterFournisseur(f);
                        }
                    }
                    lecteur.close();
                    System.out.println(" Fournisseurs chargés depuis le fichier !");
                } else {
                    System.out.println(" Fichier fournisseurs.txt introuvable (il sera créé à la sauvegarde).");
                }
            } catch (Exception e) {
                System.out.println(" Erreur lors du chargement des fournisseurs : " + e.getMessage());
            }
            // Sauvegarde des articles
            try (java.io.BufferedWriter writer = new java.io.BufferedWriter(new java.io.FileWriter("articles.txt"))) {
                for (Article a : m1.getStock().getArticles()) {
                    writer.write(a.getCode() + ";" + a.getNom() + ";" + a.getPrix() + ";" + a.getQtitStock());
                    writer.newLine();
                }
                System.out.println(" Articles sauvegardés dans articles.txt !");
            } catch (IOException e) {
                System.out.println(" Erreur de sauvegarde des articles : " + e.getMessage());
            }
            // Sauvegarde des fournisseurs
            try (java.io.BufferedWriter writer = new java.io.BufferedWriter(new java.io.FileWriter("fournisseurs.txt"))) {
                for (Fournisseur f : m1.getFournisseurs()) {
                    writer.write(f.getRaisonSocial() + ";" + f.getAdresse());
                    writer.newLine();
                }
                System.out.println("Fournisseurs sauvegardés dans fournisseurs.txt !");
            } catch (IOException e) {
                System.out.println("Erreur de sauvegarde des fournisseurs : " + e.getMessage());
            }


            do {
                System.out.println("\n====== MENU PRINCIPAL ======");
                System.out.println("1 - Gestion Article");
                System.out.println("2 - Gestion Magasin");
                System.out.println("0 - Quitter");
                System.out.print("Choix : ");
                choix = sc.nextInt();

                switch (choix) {
                    case 1:
                        System.out.println("\n--- Gestion Article ---");
                        System.out.println("1 - Ajouter un article");
                        System.out.println("2 - Supprimer un article");
                        System.out.println("3 - Afficher le stock");
                        System.out.println("4 - Retour");
                        int choixArt = sc.nextInt();

                        switch (choixArt) {
                            case 1:
                                System.out.print("Code : "); int code = sc.nextInt();
                                sc.nextLine();
                                System.out.print("Nom : "); String nom = sc.nextLine();
                                System.out.print("Prix : "); float prix = sc.nextFloat();
                                System.out.print("Quantité : "); int qt = sc.nextInt();
                                Article a = new Article(code, nom, prix, qt, null);
                                m1.getStock().insertion(a);
                                break;
                            case 2:
                                System.out.print("Code à supprimer : ");
                                int c = sc.nextInt();
                                m1.getStock().supprime(c);
                                break;
                            case 3:
                                m1.getStock().affiche();
                                break;
                            default: break;
                        }
                        break;

                    case 2:
                        m1.affiche();
                        break;
                }

            } while (choix != 0);

            System.out.println(" Fin du programme !");
        }
    }

