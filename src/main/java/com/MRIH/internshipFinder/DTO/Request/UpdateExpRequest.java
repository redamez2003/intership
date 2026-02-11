package com.MRIH.internshipFinder.DTO.Request;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UpdateExpRequest {

    private String titre;       // Sans @JsonProperty
    private String entreprise;
    private String dateDebut;
    private String dateFin;
    private String description;

    public UpdateExpRequest(String titre, String entreprise, String dateDebut, String dateFin,String description) {
        this.titre = titre;
        this.entreprise = entreprise;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.description=description;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getEntreprise() {
        return entreprise;
    }

    public void setEntreprise(String entreprise) {
        this.entreprise = entreprise;
    }

    public String getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(String dateDebut) {
        this.dateDebut = dateDebut;
    }

    public String getDateFin() {
        return dateFin;
    }

    public void setDateFin(String dateFin) {
        this.dateFin = dateFin;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
