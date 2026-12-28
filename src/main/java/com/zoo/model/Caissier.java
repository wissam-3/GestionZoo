package com.zoo.model;

import java.time.LocalDate;
import java.util.Objects;

public class Caissier extends Employe {
    private String poste;

    public Caissier(int id, String nom, String prenom, double salaire, LocalDate date, String poste) {
        super(id, nom, prenom, salaire, date);
        this.poste = poste;
    }

    @Override public String toString() {
        return super.toString() + " | Poste: " + poste;
    }

    @Override public int hashCode() { return Objects.hash(super.hashCode(), poste); }

    @Override public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        Caissier other = (Caissier) obj;
        return Objects.equals(poste, other.poste);
    }
}