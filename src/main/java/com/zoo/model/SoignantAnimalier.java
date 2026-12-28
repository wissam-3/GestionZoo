package com.zoo.model;

import java.time.LocalDate;
import java.util.Objects;

public class SoignantAnimalier extends Employe {
    private String specialite;

    public SoignantAnimalier(int id, String nom, String prenom, double salaire, LocalDate date, String specialite) {
        super(id, nom, prenom, salaire, date);
        this.specialite = specialite;
    }

    public void nourrir() { System.out.println(prenom + " nourrit les animaux."); }

    @Override public String toString() {
        return super.toString() + " | Spécialité: " + specialite;
    }

    @Override public int hashCode() { return Objects.hash(super.hashCode(), specialite); }

    @Override public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        SoignantAnimalier other = (SoignantAnimalier) obj;
        return Objects.equals(specialite, other.specialite);
    }
}