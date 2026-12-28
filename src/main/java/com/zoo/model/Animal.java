package com.zoo.model;

import java.util.Objects;

public abstract class Animal {
    private final String id;
    private String nom;
    private int age;
    private double poids;
    private String espece;
    private String sexe;

    public record BilanSante(String etat, double temperature) {}

    public static class StatistiquesAnimal {
        private final int nbRepas;
        private final int nbSoins;

        public StatistiquesAnimal(int nbRepas, int nbSoins) {
            this.nbRepas = nbRepas;
            this.nbSoins = nbSoins;
        }

        public int getNbRepas() { return nbRepas; }
        public int getNbSoins() { return nbSoins; }

        @Override
        public String toString() {
            return "StatistiquesAnimal{repas=" + nbRepas + ", soins=" + nbSoins + "}";
        }
    }

    public class DossierMedical {
        private String historique = "";

        public void ajouterNote(String note) {
            historique += "[" + id + " - " + nom + " - " + age + " ans] " + note + "\n";
        }

        public void afficherDossier() {
            System.out.println("=== Dossier médical de " + nom + " ===");
            System.out.println(historique.isEmpty() ? "Aucune note." : historique);
        }
    }

    public Animal(String id, String nom, int age, double poids, String espece, String sexe) {
        if (id == null || id.isEmpty()) throw new IllegalArgumentException("L'ID ne peut pas être null ou vide.");
        if (nom == null || nom.isEmpty()) throw new IllegalArgumentException("Le nom ne peut pas être null ou vide.");
        if (age < 0) throw new IllegalArgumentException("L'âge ne peut pas être négatif.");
        if (age > 200) throw new IllegalArgumentException("L'âge semble irréaliste.");
        if (poids <= 0) throw new IllegalArgumentException("Le poids doit être strictement positif.");
        if (espece == null || espece.isEmpty()) throw new IllegalArgumentException("L'espèce ne peut pas être null ou vide.");
        if (sexe == null || !(sexe.equalsIgnoreCase("M") || sexe.equalsIgnoreCase("F")))
            throw new IllegalArgumentException("Le sexe doit être 'M' ou 'F'.");

        this.id = id.trim();
        this.nom = nom.trim();
        this.age = age;
        this.poids = poids;
        this.espece = espece.trim();
        this.sexe = sexe.toUpperCase();
    }

    public String getId() { return id; }
    public String getNom() { return nom; }
    public int getAge() { return age; }
    public double getPoids() { return poids; }
    public String getEspece() { return espece; }
    public String getSexe() { return sexe; }

    public void setNom(String nom) { this.nom = nom.trim(); }
    public void setAge(int age) { this.age = age; }
    public void setPoids(double poids) { this.poids = poids; }
    public void setSexe(String sexe) { this.sexe = sexe.toUpperCase(); }

    public abstract String getTypeAnimal();

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Animal other = (Animal) obj;
        return Objects.equals(id, other.id);
    }

    @Override
    public String toString() {
        return "[" + getTypeAnimal() + "] ID: " + id + " | Nom: " + nom
                + " | Âge: " + age + " ans | Poids: " + poids + " kg"
                + " | Espèce: " + espece + " | Sexe: " + sexe;
    }
}