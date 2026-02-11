package com.MRIH.internshipFinder.DTO.Request;

import java.util.List;

public class UpdateEtudiantRequest {
    private String ville;
    private String domaine;
    private String annescolaire;
    private String niveau;
    private String photo;
    private String nationalite;

    private String status;
    private String tel;
    private String email;
    private List<CompetenceRequest> competences;

    private List<ExperienceRequest> experiences;


    public List<CompetenceRequest> getCompetences() {
        return competences;
    }

    public void setCompetences(List<CompetenceRequest> competences) {
        this.competences = competences;
    }

    public List<ExperienceRequest> getExperiences() {
        return experiences;
    }

    public void setExperiences(List<ExperienceRequest> experiences) {
        this.experiences = experiences;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getVille() {
        return ville;
    }

    public void setAddress(String ville) {
        this.ville = ville;
    }

    public String getDomaine() {
        return domaine;
    }

    public void setDomaine(String domaine) {
        this.domaine = domaine;
    }

    public String getAnnescolaire() {
        return annescolaire;
    }

    public void setAnnescolaire(String annescolaire) {
        this.annescolaire = annescolaire;
    }

    public String getNiveau() {
        return niveau;
    }

    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getNationalite() {
        return nationalite;
    }

    public void setNationalite(String nationalite) {
        this.nationalite = nationalite;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }
}
