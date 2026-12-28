package com.zoo.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Enclos {
    private int idEnclos;
    private String nom;
    private int capaciteMax;
    private double superficie;
    private TypeEnclos typeEnclos;
    private List<Animal> animaux = new ArrayList<>();

    public Enclos(int idEnclos, String nom, int capaciteMax, double superficie, TypeEnclos typeEnclos) {
        this.idEnclos = idEnclos;
        this.nom = nom;
        this.capaciteMax = capaciteMax;
        this.superficie = superficie;
        this.typeEnclos = typeEnclos;
    }

    public void ajouterAnimal(Animal a) {
        if (a == null || animaux.contains(a)) return;
        if (animaux.size() >= capaciteMax) { System.out.println("Enclos plein !"); return; }
        animaux.add(a);
    }

    public void retirerAnimal(Animal a) { animaux.remove(a); }
    public List<Animal> afficherAnimaux() { return new ArrayList<>(animaux); }
    public boolean verifierCapacite() { return animaux.size() < capaciteMax; }
    public int calculerNombreAnimaux() { return animaux.size(); }

    public int getIdEnclos() { return idEnclos; }
    public String getNom() { return nom; }
    public int getCapaciteMax() { return capaciteMax; }
    public double getSuperficie() { return superficie; }
    public TypeEnclos getTypeEnclos() { return typeEnclos; }

    @Override public String toString() {
        return "Enclos{id=" + idEnclos + ", nom='" + nom + "', type=" + typeEnclos
                + ", animaux=" + animaux.size() + "/" + capaciteMax + "}";
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Enclos)) return false;
        Enclos e = (Enclos) o;
        return idEnclos == e.idEnclos && Objects.equals(nom, e.nom);
    }

    @Override public int hashCode() { return Objects.hash(idEnclos, nom); }
}