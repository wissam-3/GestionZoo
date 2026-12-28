package com.zoo.model;

import java.time.LocalDate;
import java.util.Objects;

public class Veterinaire extends Employe {
    private String specialite;

    public Veterinaire(int id, String nom, String prenom, double salaire, LocalDate date, String specialite) {
        super(id, nom, prenom, salaire, date);
        this.specialite = specialite;
    }

    public void examinerAnimal() { System.out.println(prenom + " examine un animal."); }

    @Override public double calculerSalaire() { return super.calculerSalaire() + 500; }

    @Override public String toString() {
        return super.toString() + " | Spécialité: " + specialite;
    }

    @Override public int hashCode() { return Objects.hash(super.hashCode(), specialite); }

    @Override public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        Veterinaire other = (Veterinaire) obj;
        return Objects.equals(specialite, other.specialite);
    }
}