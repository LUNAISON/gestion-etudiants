import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    
    static class Etudiant {
        int id;
        String nom;
        int age;

        public Etudiant(int id, String nom, int age) {
            this.id = id;
            this.nom = nom;
            this.age = age;
        }

        public void afficher() {
            System.out.println("ID: " + id + ", Nom: " + nom + ", Age: " + age);
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Etudiant> liste = new ArrayList<>();
        int choix;
        
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Ajouter");
            System.out.println("2. Afficher");
            System.out.println("3. Rechercher");
            System.out.println("4. Supprimer");
            System.out.println("5. Modifier un étudiant");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            
            switch (choix) {
                case 1:
                    System.out.print("ID : ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nom : ");
                    String nom = sc.nextLine();
                    System.out.print("Age : ");
                    int age = sc.nextInt();
                    Etudiant e = new Etudiant(id, nom, age);
                    liste.add(e);
                    System.out.println("Étudiant ajouté !");
                    break;
                case 2:
                    if (liste.isEmpty()) {
                        System.out.println("Aucun étudiant.");
                    } else {
                        System.out.println("Liste des étudiants :");
                        for (Etudiant et : liste) {
                            et.afficher();
                        }
                    }
                    break;
                case 3:
                    System.out.print("Entrer ID à rechercher : ");
                    int idRecherche = sc.nextInt();
                    boolean trouve = false;
                    for (Etudiant et : liste) {
                        if (et.id == idRecherche) {
                            System.out.println("Etudiant trouve :");
                            et.afficher();
                            trouve = true;
                            break;
                        }
                    }
                    if (!trouve) {
                        System.out.println("Etudiant non trouve.");
                    }
                    break;
                case 4:
                    System.out.print("Entrer ID à supprimer : ");
                    int idSup = sc.nextInt();
                    boolean supprime = false;
                    for (Etudiant et : liste) {
                        if (et.id == idSup) {
                            liste.remove(et);
                            System.out.println("Etudiant supprimé !");
                            supprime = true;
                            break;
                        }
                    }
                    if (!supprime) {
                        System.out.println("Etudiant non trouve.");
                    }
                    break;
                case 5:
                    System.out.print("ID à modifier : ");
                    int idModif = sc.nextInt();
                    sc.nextLine();
                    boolean modifie = false;
                    for (Etudiant et : liste) {
                        if (et.id == idModif) {
                            System.out.print("Nouveau nom : ");
                            String nouveauNom = sc.nextLine();
                            System.out.print("Nouvel age : ");
                            int nouvelAge = sc.nextInt();
                            et.nom = nouveauNom;
                            et.age = nouvelAge;
                            System.out.println("Étudiant modifié !");
                            modifie = true;
                            break;
                        }
                    }
                    if (!modifie) {
                        System.out.println("Étudiant non trouvé.");
                    }
                    break;
                case 0:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide !");
            }
        } while (choix != 0);
        
        sc.close();
    }
}
