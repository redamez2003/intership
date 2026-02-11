package com.MRIH.internshipFinder.DTO.Request;

import java.time.LocalDate;

public class ExperienceRequest {
    private String entreprise;
    private String titre;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String description;

    public ExperienceRequest(String entreprise, String titre, LocalDate dateDebut, LocalDate dateFin, String description) {
        this.entreprise = entreprise;
        this.titre = titre;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.description = description;
    }
    public String getEntreprise() {
        return entreprise;
    }

    public void setEntreprise(String entreprise) {
        this.entreprise = entreprise;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
