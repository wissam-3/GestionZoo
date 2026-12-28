package com.zoo.model;

import java.util.Objects;

public class Poisson extends Animal {
    private String typeEau;

    public Poisson(String id, String nom, int age, double poids, String espece, String sexe, String typeEau) {
        super(id, nom, age, poids, espece, sexe);
        this.typeEau = typeEau;
    }

    public String getTypeEau() { return typeEau; }

    @Override public String getTypeAnimal() { return "Poisson"; }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        Poisson other = (Poisson) obj;
        return Objects.equals(typeEau, other.typeEau);
    }

    @Override public int hashCode() { return Objects.hash(super.hashCode(), typeEau); }

    @Override public String toString() { return super.toString() + " | Eau: " + typeEau; }
}