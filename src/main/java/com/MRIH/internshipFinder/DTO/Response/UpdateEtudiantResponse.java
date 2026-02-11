package com.MRIH.internshipFinder.DTO.Response;

import java.util.List;

public class UpdateEtudiantResponse {
    private String fullName;
    private String email;
    private String address;
    private String photo;
    private String domaine;
    private List<String> competencesTech; // Liste des compétences techniques
    private String annescolaire;
    private String dateinsc;

    public UpdateEtudiantResponse(String fullName, String email, String address, String photo, String domaine, List<String> competencesTech, String dateinsc) {
        this.fullName = fullName;
        this.email = email;
        this.address = address;
        this.photo = photo;
        this.domaine = domaine;
        this.competencesTech = competencesTech;
        this.dateinsc = dateinsc;
    }

    // Getters et Setters pour tous les attributs

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getDomaine() {
        return domaine;
    }

    public void setDomaine(String domaine) {
        this.domaine = domaine;
    }

    public List<String> getCompetencesTech() {
        return competencesTech;
    }

    public void setCompetencesTech(List<String> competencesTech) {
        this.competencesTech = competencesTech;
    }

    public String getAnnescolaire() {
        return annescolaire;
    }

    public void setAnnescolaire(String annescolaire) {
        this.annescolaire = annescolaire;
    }

    public String getDateinsc() {
        return dateinsc;
    }

    public void setDateinsc(String dateinsc) {
        this.dateinsc = dateinsc;
    }
}
