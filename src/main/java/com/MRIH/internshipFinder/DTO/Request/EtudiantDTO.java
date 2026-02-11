/*package com.MRIH.internshipFinder.DTO.Request;

import com.MRIH.internshipFinder.DTO.Response.LoginResponse;
import com.MRIH.internshipFinder.Model.Competence;
import com.MRIH.internshipFinder.Model.Education;
import com.MRIH.internshipFinder.Model.Etudiant;
import com.MRIH.internshipFinder.Model.Langue;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EtudiantDTO {
    private String fullName;
    private String dateN;
    private String address;
    private String domaine;
    private String annescolaire;
    private String niveau;
    private String img_url;
    private String nationalite;
    private String status;
    private String tel;
    private String email;
    private String dateinsc;
    private List<CompetenceDTO> competences = new ArrayList<>();
    private List<ExperienceDTO> experiences= new ArrayList<>();
    private List<Langue> langue= new ArrayList<>();
    private List<Education> education= new ArrayList<>();


    public EtudiantDTO(String fullName, String dateN, String address, String domaine, String annescolaire, String niveau, String img_url, String nationalite, String status, String tel, String email, String dateinsc) {
        this.fullName = fullName;
        this.dateN = dateN;
        this.address = address;
        this.domaine = domaine;
        this.annescolaire = annescolaire;
        this.niveau = niveau;
        this.img_url = img_url;
        this.nationalite = nationalite;
        this.status = status;
        this.tel = tel;
        this.email = email;
        this.dateinsc = dateinsc;
        this.competences = competences;
        this.experiences = experiences;
        this.langue = langue;
        this.education = education;
    }
    public EtudiantDTO(Etudiant etudiant) {
        this.fullName = etudiant.getFullName();
        this.dateN = etudiant.getDateN();
        this.address = etudiant.getAddress();
        this.domaine = etudiant.getDomaine();
        this.annescolaire = etudiant.getAnnescolaire();
        this.niveau = etudiant.getNiveau();
        this.img_url = etudiant.getImg_url();
        this.nationalite = etudiant.getNationalite();
        this.status = etudiant.getStatus();
        this.tel = etudiant.getTel();
        this.email = etudiant.getEmail();
        this.dateinsc = etudiant.getDateinsc();


        this.competences = etudiant.getCompetences().stream()
                .map(CompetenceDTO::new)
                .collect(Collectors.toList());

        this.experiences = etudiant.getExperiences().stream()
                .map(ExperienceDTO::new)
                .collect(Collectors.toList());

        this.langue = etudiant.getLangue();
        this.education = etudiant.getEducation();
    }





    public EtudiantDTO(LoginResponse etudiant) {

    }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getDateN() { return dateN; }
    public void setDateN(String dateN) { this.dateN = dateN; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getDomaine() { return domaine; }
    public void setDomaine(String domaine) { this.domaine = domaine; }

    public String getAnnescolaire() { return annescolaire; }
    public void setAnnescolaire(String annescolaire) { this.annescolaire = annescolaire; }

    public String getNiveau() { return niveau; }
    public void setNiveau(String niveau) { this.niveau = niveau; }

    public String getImg_url() { return img_url; }
    public void setImg_url(String img_url) { this.img_url = img_url; }

    public String getNationalite() { return nationalite; }
    public void setNationalite(String nationalite) { this.nationalite = nationalite; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getTel() { return tel; }
    public void setTel(String tel) { this.tel = tel; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDateinsc() { return dateinsc; }
    public void setDateinsc(String dateinsc) { this.dateinsc = dateinsc; }
}*/
package com.MRIH.internshipFinder.DTO.Request;

import com.MRIH.internshipFinder.Model.Competence;
import com.MRIH.internshipFinder.Model.Education;
import com.MRIH.internshipFinder.Model.Etudiant;
import com.MRIH.internshipFinder.Model.Experience;
import com.MRIH.internshipFinder.Model.Langue;

import java.util.List;
import java.util.stream.Collectors;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EtudiantDTO {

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
    private List<ExperienceDTO> experiences;

    @JsonProperty("langues")
    private List<LangueDTO> langues;

    @JsonProperty("education")
    private List<EducationDTO> education;

    // Constructeur
    public EtudiantDTO(Etudiant etudiant) {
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
                .map(experience -> new ExperienceDTO(
                        experience.getEntreprise(),
                        experience.getTitre(),
                        experience.getDateDebut(),
                        experience.getDateFin(),
                        experience.getDescription()
                ))
                .collect(Collectors.toList());


        this.langues = etudiant.getLangues().stream()
                .map(langue -> new LangueDTO(langue.getLibelle(), langue.getNiveau())) // Extract fields
                .collect(Collectors.toList());

        this.education = etudiant.getEducation().stream()
                .map(education -> new EducationDTO(education.getEtablissement(), education.getDiplome(), education.getSpecialisation(), education.getDate_de_diplomation())) // Extract fields
                .collect(Collectors.toList());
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

    public List<ExperienceDTO> getExperiences() { return experiences; }
    public void setExperiences(List<ExperienceDTO> experiences) { this.experiences = experiences; }

    public List<LangueDTO> getLangues() { return langues; }
    public void setLangues(List<LangueDTO> langues) { this.langues = langues; }

    public List<EducationDTO> getEducation() { return education; }
    public void setEducation(List<EducationDTO> education) { this.education = education; }
}