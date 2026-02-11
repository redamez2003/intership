package com.MRIH.internshipFinder.DTO.Request;

public class CompetenceRequest {
    private String libelle;

    public CompetenceRequest() {}

    public CompetenceRequest(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }
}
