package service;

import model.Etudiant;
import model.Matiere;
import model.Note;
import java.util.ArrayList;
import java.util.List;

public class GestionClasse {
    // Listes pour stocker nos données en mémoire
    private List<Etudiant> etudiants = new ArrayList<>();
    private List<Matiere> matieres = new ArrayList<>();
    private List<Note> notes = new ArrayList<>();

    // Méthodes d'ajout
    public void ajouterEtudiant(Etudiant e) { etudiants.add(e); }
    public void ajouterMatiere(Matiere m) { matieres.add(m); }
    public void ajouterNote(Note n) { notes.add(n); }

    // Getters pour les listes (nécessaire pour les boucles de saisie)
    public List<Etudiant> getEtudiants() { return etudiants; }
    public List<Matiere> getMatieres() { return matieres; }

    /**
     * Calcule la moyenne pondérée d'un étudiant spécifique.
     * Formule : Somme(Note * Coef) / Somme(Coefs)
     */
    public double calculerMoyenneEtudiant(Etudiant e) {
        double sommeNotes = 0;
        double sommeCoefs = 0;

        for (Note n : notes) {
            // On ne prend que les notes de CET étudiant
            if (n.getEtudiant().equals(e)) {
                sommeNotes += n.getValeur() * n.getMatiere().getCoef();
                sommeCoefs += n.getMatiere().getCoef();
            }
        }

        if (sommeCoefs == 0) return 0; // Évite la division par zéro
        return sommeNotes / sommeCoefs;
    }

    /**
     * Calcule la moyenne générale de toute la classe.
     * [cite: 29]
     */
    public double calculerMoyenneClasse() {
        if (etudiants.isEmpty()) return 0;
        double totalMoyennes = 0;
        for (Etudiant e : etudiants) {
            totalMoyennes += calculerMoyenneEtudiant(e);
        }
        return totalMoyennes / etudiants.size();
    }
}