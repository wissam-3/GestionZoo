package com.zoo.model;

import java.time.LocalDateTime;

public class Repas {
    private int idRepas;
    private String idAnimal;
    private int idNourriture;
    private LocalDateTime dateRepas;
    private double quantite;

    public Repas(int idRepas, String idAnimal, int idNourriture, LocalDateTime dateRepas, double quantite) {
        this.idRepas = idRepas;
        this.idAnimal = idAnimal;
        this.idNourriture = idNourriture;
        this.dateRepas = dateRepas;
        this.quantite = quantite;
    }

    public int getIdRepas() { return idRepas; }
    public String getIdAnimal() { return idAnimal; }
    public int getIdNourriture() { return idNourriture; }
    public LocalDateTime getDateRepas() { return dateRepas; }
    public double getQuantite() { return quantite; }

    @Override public String toString() {
        return "Repas{" + idRepas + ", animal=" + idAnimal + ", nourriture=" + idNourriture + ", qte=" + quantite + "}";
    }
}