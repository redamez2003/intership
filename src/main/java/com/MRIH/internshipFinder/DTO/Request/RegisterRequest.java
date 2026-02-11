package com.MRIH.internshipFinder.DTO.Request;

import com.MRIH.internshipFinder.Model.Education;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

public class RegisterRequest {
    @JsonProperty("nom_complet")
    private String nom_complet ;
    @JsonProperty("email")
    private String email;
    @JsonProperty("password")
    private String password;

    @JsonProperty("sexe")
    private String sexe ;

    public String getSexe() {
        return sexe;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }

    @JsonProperty("competences")
    private List<CompetenceDTO> competences= new ArrayList<>();
    @JsonProperty("experiences")
    private List<ExperienceDTO> experiences= new ArrayList<>();
    @JsonProperty("dateN")
    private String dateN;
    @JsonProperty("ville")
    private String ville;
    @JsonProperty("domaine")
    private String domaine;


    @JsonProperty("photo")
    private String photo;

    @JsonProperty("nationalite")
    private String nationalite;


//    @JsonProperty("status")
//    private String status;
    @JsonProperty("numero_de_telephone")
    private String numero_de_telephone;
    @JsonProperty("langues")
    private List<LangueDTO> langues= new ArrayList<>();
    @JsonProperty("education")
    private List<EducationDTO> education= new ArrayList<>();

    public void setCompetences(List<CompetenceDTO> competences) {
        this.competences = competences;
    }

    public void setExperiences(List<ExperienceDTO> experiences) {
        this.experiences = experiences;
    }

    public String getDateN() {
        return dateN;
    }

    public void setDateN(String dateN) {
        this.dateN = dateN;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getDomaine() {
        return domaine;
    }

    public void setDomaine(String domaine) {
        this.domaine = domaine;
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



    public String getTel() {
        return numero_de_telephone;
    }

    public void setTel(String tel) {
        this.numero_de_telephone = tel;
    }

    public String getFullName() {
        return nom_complet;
    }

    public void setFullName(String nom_complet) {
        this.nom_complet = nom_complet;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


    public List<CompetenceDTO> getCompetences() {
        return competences;
    }

    public String getNom_complet() {
        return nom_complet;
    }

    public void setNom_complet(String nom_complet) {
        this.nom_complet = nom_complet;
    }

    public String getNumero_de_telephone() {
        return numero_de_telephone;
    }

    public void setNumero_de_telephone(String numero_de_telephone) {
        this.numero_de_telephone = numero_de_telephone;
    }

    public List<LangueDTO> getLangues() {
        return langues;
    }

    public void setLangues(List<LangueDTO> langues) {
        this.langues = langues;
    }

    public List<EducationDTO> getEducation() {
        return education;
    }

    public void setEducation(List<EducationDTO> education) {
        this.education = education;
    }

    public List<ExperienceDTO> getExperiences() {
        return experiences;
    }




}
