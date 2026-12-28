package com.zoo.model;

import java.util.Objects;

public class Mammifere extends Animal {
    private boolean aDesPoils;

    public Mammifere(String id, String nom, int age, double poids, String espece, String sexe, boolean aDesPoils) {
        super(id, nom, age, poids, espece, sexe);
        this.aDesPoils = aDesPoils;
    }

    public boolean isADesPoils() { return aDesPoils; }

    @Override public String getTypeAnimal() { return "Mammifère"; }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        Mammifere other = (Mammifere) obj;
        return aDesPoils == other.aDesPoils;
    }

    @Override public int hashCode() { return Objects.hash(super.hashCode(), aDesPoils); }

    @Override public String toString() { return super.toString() + " | Poils: " + aDesPoils; }
}