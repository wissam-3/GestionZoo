package com.zoo.model;

import java.util.Objects;

public class Reptile extends Animal {
    private boolean estVenimeux;

    public Reptile(String id, String nom, int age, double poids, String espece, String sexe, boolean estVenimeux) {
        super(id, nom, age, poids, espece, sexe);
        this.estVenimeux = estVenimeux;
    }

    public boolean isEstVenimeux() { return estVenimeux; }

    @Override public String getTypeAnimal() { return "Reptile"; }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        Reptile other = (Reptile) obj;
        return estVenimeux == other.estVenimeux;
    }

    @Override public int hashCode() { return Objects.hash(super.hashCode(), estVenimeux); }

    @Override public String toString() { return super.toString() + " | Venimeux: " + estVenimeux; }
}