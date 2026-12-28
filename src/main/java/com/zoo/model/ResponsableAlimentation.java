package com.zoo.model;

import java.time.LocalDate;
import java.util.Objects;

public class ResponsableAlimentation extends Employe {
    private String service;

    public ResponsableAlimentation(int id, String nom, String prenom, double salaire, LocalDate date, String service) {
        super(id, nom, prenom, salaire, date);
        this.service = service;
    }

    @Override public String toString() {
        return super.toString() + " | Service: " + service;
    }

    @Override public int hashCode() { return Objects.hash(super.hashCode(), service); }

    @Override public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        ResponsableAlimentation other = (ResponsableAlimentation) obj;
        return Objects.equals(service, other.service);
    }
}