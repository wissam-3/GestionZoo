package com.zoo.model;

import java.time.LocalDateTime;

public class SoinMedical {
    private int idSoin;
    private String idAnimal;
    private LocalDateTime dateSoin;
    private String description;
    private String traitement;

    public SoinMedical(int idSoin, String idAnimal, LocalDateTime dateSoin, String description, String traitement) {
        this.idSoin = idSoin;
        this.idAnimal = idAnimal;
        this.dateSoin = dateSoin;
        this.description = description;
        this.traitement = traitement;
    }

    public int getIdSoin() { return idSoin; }
    public String getIdAnimal() { return idAnimal; }
    public LocalDateTime getDateSoin() { return dateSoin; }
    public String getDescription() { return description; }
    public String getTraitement() { return traitement; }

    @Override public String toString() {
        return "Soin{" + idSoin + ", animal=" + idAnimal + ", desc='" + description + "'}";
    }
}