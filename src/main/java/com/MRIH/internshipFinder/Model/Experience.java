package com.MRIH.internshipFinder.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
@Table(name = "experience")
public class Experience {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "entreprise")
    private String entreprise;
    @Column(name = "titre")
    private String titre;
    @JsonProperty("date_de_debut")
    @Column(name = "date_de_debut")
    private String date_de_debut;
    @JsonProperty("date_de_fin")
    @Column(name="date_de_fin")
    private String date_de_fin;
    @Column(name = "description")
    private String description;

    @ManyToOne
    @JoinColumn(name = "etudiant_id")
    private Etudiant etudiant;

    public Experience() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getDateDebut() {
        return date_de_debut;
    }

    public void setDateDebut(String date_de_debut) {
        this.date_de_debut = date_de_debut;
    }

    public String getDateFin() {
        return date_de_fin;
    }

    public void setDateFin(String dateFin) {
        this.date_de_fin = dateFin;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }
    public Experience(String entreprise, String titre, String dateDebut, String dateFin, String description, Etudiant etudiant) {
        this.entreprise = entreprise;
        this.titre = titre;
        this.date_de_debut = dateDebut;
        this.date_de_fin = dateFin;
        this.description = description;
        this.etudiant = etudiant;
    }
}
