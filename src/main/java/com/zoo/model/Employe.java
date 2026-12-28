package com.zoo.model;

import java.time.LocalDate;
import java.util.Objects;

public class Employe {
    protected int idEmploye;
    protected String nom;
    protected String prenom;
    protected double salaire;
    protected LocalDate dateEmbauche;

    public Employe(int idEmploye, String nom, String prenom, double salaire, LocalDate dateEmbauche) {
        this.idEmploye = idEmploye;
        this.nom = nom;
        this.prenom = prenom;
        this.salaire = salaire;
        this.dateEmbauche = dateEmbauche;
    }

    public void afficherInformations() { System.out.println(this); }
    public double calculerSalaire() { return salaire; }

    public int getIdEmploye() { return idEmploye; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public double getSalaire() { return salaire; }
    public LocalDate getDateEmbauche() { return dateEmbauche; }

    public void setSalaire(double s) { this.salaire = s; }

    @Override public String toString() {
        return getClass().getSimpleName() + " [id=" + idEmploye + ", nom=" + nom + ", prenom=" + prenom
                + ", salaire=" + salaire + ", embauche=" + dateEmbauche + "]";
    }

    @Override public int hashCode() { return Objects.hash(idEmploye); }

    @Override public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Employe other = (Employe) obj;
        return idEmploye == other.idEmploye;
    }
}