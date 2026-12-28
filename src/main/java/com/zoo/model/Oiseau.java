package com.zoo.model;

import java.util.Objects;

public class Oiseau extends Animal {
    private double envergure;

    public Oiseau(String id, String nom, int age, double poids, String espece, String sexe, double envergure) {
        super(id, nom, age, poids, espece, sexe);
        this.envergure = envergure;
    }

    public double getEnvergure() { return envergure; }

    @Override public String getTypeAnimal() { return "Oiseau"; }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        Oiseau other = (Oiseau) obj;
        return Double.compare(other.envergure, envergure) == 0;
    }

    @Override public int hashCode() { return Objects.hash(super.hashCode(), envergure); }

    @Override public String toString() { return super.toString() + " | Envergure: " + envergure + "m"; }
}