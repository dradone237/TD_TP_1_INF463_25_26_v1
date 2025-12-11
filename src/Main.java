import model.Etudiant;
import model.Matiere;
import model.Note;
import service.GestionClasse;

import java.util.Scanner;

public class Main { // J'ai renommé la classe "Application" en "Main" pour coller à ton fichier
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GestionClasse gestion = new GestionClasse();

        System.out.println("=== GESTION DE CLASSE (Démarrage) ===");

        // --- PARTIE 1 : SAISIE ---

        // 1. Saisie des matières
        System.out.print("Combien de matières enseignées ? ");
        int nbMatieres = scanner.nextInt();
        scanner.nextLine(); // Toujours vider le buffer après un nextInt

        for (int i = 0; i < nbMatieres; i++) {
            System.out.println("--- Création Matière " + (i + 1) + " ---");
            System.out.print("Code (ex: INF101) : ");
            String code = scanner.nextLine();
            System.out.print("Nom (ex: Java) : ");
            String nom = scanner.nextLine();
            System.out.print("Coefficient : ");
            double coef = scanner.nextDouble();
            scanner.nextLine(); // Vider buffer

            gestion.ajouterMatiere(new Matiere(code, nom, coef));
        }

        // 2. Saisie des étudiants et des notes
        System.out.print("\nEntrez l'effectif de la classe : ");
        int effectif = scanner.nextInt();
        scanner.nextLine(); // Vider buffer

        for (int i = 0; i < effectif; i++) {
            System.out.println("\n--- Etudiant " + (i + 1) + " ---");
            System.out.print("Matricule : "); String mat = scanner.nextLine();
            System.out.print("Nom : "); String nom = scanner.nextLine();
            System.out.print("Prénom : "); String prenom = scanner.nextLine();
            System.out.print("Age : "); int age = scanner.nextInt();
            scanner.nextLine(); // Vider buffer

            Etudiant e = new Etudiant(mat, nom, prenom, age);
            gestion.ajouterEtudiant(e);

            // Saisie immédiate des notes pour cet étudiant
            System.out.println("--> Notes pour " + prenom + " :");
            for (Matiere m : gestion.getMatieres()) {
                System.out.print("Note en " + m.getNom() + " : ");
                double val = scanner.nextDouble();
                gestion.ajouterNote(new Note(e, m, val));
            }
            scanner.nextLine(); // Vider buffer à la fin du tour
        }

        // --- PARTIE 2 : MENU ---
        int choix;
        do {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1. Afficher par ordre de mérite");
            System.out.println("2. Premier et Dernier de la classe");
            System.out.println("3. Afficher les admis");
            System.out.println("4. Moyenne générale de la classe");
            System.out.println("5. Quitter");
            System.out.print("Votre choix : ");
            choix = scanner.nextInt();

            switch (choix) {
                case 1:
                    // Tri par mérite (Note: ceci modifie l'ordre de la liste interne)
                    gestion.getEtudiants().sort((e1, e2) -> Double.compare(
                            gestion.calculerMoyenneEtudiant(e2),
                            gestion.calculerMoyenneEtudiant(e1)
                    ));
                    System.out.println("\n--- CLASSEMENT ---");
                    for (Etudiant e : gestion.getEtudiants()) {
                        System.out.printf("%s %s - Moyenne: %.2f\n",
                                e.getNom(), e.getPrenom(), gestion.calculerMoyenneEtudiant(e));
                    }
                    break;

                case 2:
                    // On retrie pour être sûr
                    gestion.getEtudiants().sort((e1, e2) -> Double.compare(
                            gestion.calculerMoyenneEtudiant(e2),
                            gestion.calculerMoyenneEtudiant(e1)
                    ));
                    if (!gestion.getEtudiants().isEmpty()) {
                        Etudiant premier = gestion.getEtudiants().get(0);
                        Etudiant dernier = gestion.getEtudiants().get(gestion.getEtudiants().size() - 1);
                        System.out.printf("\nPremier : %s (%.2f)\n", premier.getNom(), gestion.calculerMoyenneEtudiant(premier));
                        System.out.printf("Dernier : %s (%.2f)\n", dernier.getNom(), gestion.calculerMoyenneEtudiant(dernier));
                    } else {
                        System.out.println("Aucun étudiant enregistré.");
                    }
                    break;

                case 3:
                    System.out.println("\n--- LISTE DES ADMIS ---");
                    for (Etudiant e : gestion.getEtudiants()) {
                        if (gestion.calculerMoyenneEtudiant(e) >= 10) {
                            System.out.println(e.getNom() + " " + e.getPrenom());
                        }
                    }
                    break;

                case 4:
                    System.out.printf("\nMoyenne de la classe : %.2f\n", gestion.calculerMoyenneClasse());
                    break;

                case 5:
                    System.out.println("Fermeture du programme...");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }
        } while (choix != 5);
    }
}