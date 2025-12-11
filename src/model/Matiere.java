package model;

public class Matiere {
    private String code;
    private String nom;
    private double coef; // Coefficient

    public Matiere(String code, String nom, double coef) {
        this.code = code;
        this.nom = nom;
        this.coef = coef;
    }

    public double getCoef() { return coef; }
    public String getNom() { return nom; }
    public String getCode() { return code; }

    @Override
    public String toString() { return nom + " (Coef: " + coef + ")"; }
}