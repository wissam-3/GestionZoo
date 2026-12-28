package com.zoo.model;

import java.util.Objects;

public class Nourriture {
    private int idNourriture;
    private String nom;
    private String type;
    private double quantite;
    private String unite;

    public Nourriture(int idNourriture, String nom, String type, double quantite, String unite) {
        this.idNourriture = idNourriture;
        this.nom = nom;
        this.type = type;
        this.quantite = quantite;
        this.unite = unite;
    }

    public int getIdNourriture() { return idNourriture; }
    public String getNom() { return nom; }
    public String getType() { return type; }
    public double getQuantite() { return quantite; }
    public String getUnite() { return unite; }

    public void ajouterStock(double q) { if (q > 0) quantite += q; }
    public void retirerStock(double q) { if (q > 0 && quantite >= q) quantite -= q; }
    public boolean verifierStock() { return quantite > 0; }

    @Override public String toString() {
        return "Nourriture{id=" + idNourriture + ", nom='" + nom + "', quantite=" + quantite + " " + unite + "}";
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Nourriture)) return false;
        Nourriture that = (Nourriture) o;
        return idNourriture == that.idNourriture;
    }

    @Override public int hashCode() { return Objects.hash(idNourriture); }
}