package com.MRIH.internshipFinder.DTO.Request;

import com.MRIH.internshipFinder.Model.Competence;
import com.MRIH.internshipFinder.Model.Etudiant;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.stream.Collectors;

public class EtudiantDTOF {
    @JsonProperty("nom_complet")
    private String nom_complet;

    @JsonProperty("email")
    private String email;

    @JsonProperty("numero_de_telephone")
    private String numero_de_telephone;

    @JsonProperty("address")
    private String address;

    @JsonProperty("status")
    private String status;

    @JsonProperty("ville")
    private String ville;

    @JsonProperty("sexe")
    private String sexe;

    @JsonProperty("dateinsc")
    private String dateinsc;

    @JsonProperty("competences")
    private List<String> competences;

    @JsonProperty("experiences")
    private List<ExperienceDTOF> experiences;

    @JsonProperty("langues")
    private List<LangueDTOF> langues;

    @JsonProperty("education")
    private List<EducationDTOF> education;

    // Constructeur
    public EtudiantDTOF(Etudiant etudiant) {
        this.nom_complet = etudiant.getNomComplet();
        this.email = etudiant.getEmail();
        this.numero_de_telephone = etudiant.getNumeroDeTelephone();
        this.ville = etudiant.getVille();
        this.sexe = etudiant.getSexe();
        this.dateinsc = etudiant.getDateinsc();

        this.competences = etudiant.getCompetences().stream()
                .map(Competence::getLibelle)
                .collect(Collectors.toList());

        this.experiences = etudiant.getExperiences().stream()
                .map(experience -> new ExperienceDTOF(
                        experience.getId(),
                        experience.getEntreprise(),
                        experience.getTitre(),
                        experience.getDateDebut(),
                        experience.getDateFin(),
                        experience.getDescription()
                ))
                .collect(Collectors.toList()).reversed();


        this.langues = etudiant.getLangues().stream()
                .map(langue -> new LangueDTOF(langue.getId(),langue.getLibelle(), langue.getNiveau())) // Extract fields
                .collect(Collectors.toList()).reversed();

        this.education = etudiant.getEducation().stream()
                .map(education -> new EducationDTOF(education.getId(),education.getEtablissement(), education.getDiplome(), education.getSpecialisation(), education.getDate_de_diplomation())) // Extract fields
                .collect(Collectors.toList()).reversed();
    }


    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }





    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }

    public String getSexe() { return sexe; }
    public void setSexe(String sexe) { this.sexe = sexe; }

    public String getDateinsc() { return dateinsc; }
    public void setDateinsc(String dateinsc) { this.dateinsc = dateinsc; }

    public List<String> getCompetences() { return competences; }
    public void setCompetences(List<String> competences) { this.competences = competences; }

    public List<ExperienceDTOF> getExperiences() { return experiences; }
    public void setExperiences(List<ExperienceDTOF> experiences) { this.experiences = experiences; }

    public List<LangueDTOF> getLangues() { return langues; }
    public void setLangues(List<LangueDTOF> langues) { this.langues = langues; }

    public List<EducationDTOF> getEducation() { return education; }
    public void setEducation(List<EducationDTOF> education) { this.education = education; }
}
