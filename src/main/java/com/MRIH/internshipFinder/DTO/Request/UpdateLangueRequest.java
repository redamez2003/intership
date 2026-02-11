package com.MRIH.internshipFinder.DTO.Request;



public class UpdateLangueRequest {


    private String niveau;

    // Constructeurs
    public UpdateLangueRequest() {}

    public UpdateLangueRequest(String niveau) {
        this.niveau = niveau;
    }

    // Getters et Setters
    public String getNiveau() {
        return niveau;
    }

    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }
}