package com.MRIH.internshipFinder.DTO.Request;

import com.MRIH.internshipFinder.Model.Experience;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class ExperienceDTO {
    private String entreprise;
    private String titre;
    @JsonProperty("date_de_debut")
    private String date_de_debut;
    @JsonProperty("date_de_fin")
    private String date_de_fin;
    private String description;
    private int dureeExperienceEnMois;

    public ExperienceDTO() {}

    public ExperienceDTO(String entreprise, String titre, String dateDebut, String dateFin, String description) {
        this.entreprise = entreprise;
        this.titre = titre;
        this.date_de_debut = dateDebut;
        this.date_de_fin = dateFin;
        this.description = description;
        this.dureeExperienceEnMois = calculerDureeExperienceEnMois();
    }
    public ExperienceDTO(Experience experience) {
        this.titre = experience.getTitre();
        this.entreprise = experience.getEntreprise();
        this.date_de_debut = experience.getDateDebut();
        this.date_de_fin = experience.getDateFin();
        this.description = experience.getDescription();
        this.dureeExperienceEnMois = calculerDureeExperienceEnMois();

    }

   /* public int calculerDureeExperienceEnMois() {
        if (date_de_debut != null && date_de_fin != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate debut = LocalDate.parse(date_de_debut, formatter);
            LocalDate fin = LocalDate.parse(date_de_fin, formatter);
            return (int) Period.between(debut, fin).toTotalMonths();
        }
        return 0;
    }*/
   public int calculerDureeExperienceEnMois() {
       if (date_de_debut != null) {
           DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
           LocalDate debut = LocalDate.parse(date_de_debut, formatter);

           LocalDate fin = "en cours".equalsIgnoreCase(date_de_fin)
                   ? LocalDate.now()
                   : LocalDate.parse(date_de_fin, formatter);

           return (int) Period.between(debut, fin).toTotalMonths();
       }
       return 0;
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
