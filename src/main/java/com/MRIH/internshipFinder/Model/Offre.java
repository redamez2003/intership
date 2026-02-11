package com.MRIH.internshipFinder.Model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.Type;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "offres")
public class Offre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long originalId;

    private String title;
    private String entreprise;
    private String location;
    private String nomberofapplicants;

    private String time;


    @Lob
    @Column(columnDefinition = "LONGTEXT")
    @JdbcTypeCode(SqlTypes.LONG32VARCHAR) // Spécifique à Hibernate 6+
    private String description;

    @JsonProperty("Niveau hiérarchique")
    private String niveauHiérarchique;

    @JsonProperty("Type d’emploi")
    private String typeDemploi;

    @JsonProperty("Fonction")
    private String fonction;

    @JsonProperty("Secteurs")
    private String secteurs;

    private String joblink;

    // Constructors, getters, setters omitted for brevity

    public Long getOriginalId() {
        return originalId;
    }

    public void setOriginalId(Long originalId) {
        this.originalId = originalId;
    }

    public Offre() {}

    public Offre(Long originalId ,String title, String entreprise, String location, String nomberofapplicants,
                 String time, String description, String niveauHiérarchique, String typeDemploi,
                 String fonction, String secteurs, String joblink) {
        this.title = title;
        this.entreprise = entreprise;
        this.location = location;
        this.nomberofapplicants = nomberofapplicants;
        this.time = time;
        this.description = description;
        this.niveauHiérarchique = niveauHiérarchique;
        this.typeDemploi = typeDemploi;
        this.fonction = fonction;
        this.secteurs = secteurs;
        this.joblink = joblink;
        this.originalId = originalId ;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getEntreprise() { return entreprise; }
    public String getLocation() { return location; }
    public String getNomberofapplicants() { return nomberofapplicants; }
    public String getTime() { return time; }
    public String getDescription() { return description; }
    public String getNiveauHiérarchique() { return niveauHiérarchique; }
    public String getTypeDemploi() { return typeDemploi; }
    public String getFonction() { return fonction; }
    public String getSecteurs() { return secteurs; }
    public String getJoblink() { return joblink; }

    public void setId(Long id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setEntreprise(String entreprise) { this.entreprise = entreprise; }
    public void setLocation(String location) { this.location = location; }
    public void setNomberofapplicants(String nomberofapplicants) { this.nomberofapplicants = nomberofapplicants; }
    public void setTime(String time) { this.time = time; }
    public void setDescription(String description) { this.description = description; }
    public void setNiveauHiérarchique(String niveauHiérarchique) { this.niveauHiérarchique = niveauHiérarchique; }
    public void setTypeDemploi(String typeDemploi) { this.typeDemploi = typeDemploi; }
    public void setFonction(String fonction) { this.fonction = fonction; }
    public void setSecteurs(String secteurs) { this.secteurs = secteurs; }
    public void setJoblink(String joblink) { this.joblink = joblink; }
}