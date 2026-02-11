package com.MRIH.internshipFinder.DTO.Request;

import com.MRIH.internshipFinder.Model.Experience;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class ExperienceDTOF {
    private Long id;
    private String entreprise;
    private String titre;
    @JsonProperty("date_de_debut")
    private String date_de_debut;
    @JsonProperty("date_de_fin")
    private String date_de_fin;
    private String description;
    private int dureeExperienceEnMois;


    public ExperienceDTOF(Long id,String entreprise, String titre, String dateDebut, String dateFin, String description) {
        this.id=id;
        this.entreprise = entreprise;
        this.titre = titre;
        this.date_de_debut = dateDebut;
        this.date_de_fin = dateFin;
        this.description = description;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDate_de_debut() {
        return date_de_debut;
    }

    public void setDate_de_debut(String date_de_debut) {
        this.date_de_debut = date_de_debut;
    }

    public String getDate_de_fin() {
        return date_de_fin;
    }

    public void setDate_de_fin(String date_de_fin) {
        this.date_de_fin = date_de_fin;
    }

    public String getEntreprise() {
        return entreprise;
    }

    public String getTitre() {
        return titre;
    }

    public String getDateDebut() {
        return date_de_debut;
    }

    public String getDateFin() {
        return date_de_fin;
    }

    public String getDescription() {
        return description;
    }

    public int getDureeExperienceEnMois() {
        return dureeExperienceEnMois;
    }

    // Setters
    public void setEntreprise(String entreprise) {
        this.entreprise = entreprise;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setDateDebut(String dateDebut) {
        this.date_de_debut = dateDebut;
    }

    public void setDateFin(String dateFin) {
        this.date_de_fin= dateFin;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDureeExperienceEnMois(int dureeExperienceEnMois) {
        this.dureeExperienceEnMois = dureeExperienceEnMois;
    }
}
