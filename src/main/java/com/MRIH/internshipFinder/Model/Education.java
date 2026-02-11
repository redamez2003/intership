package com.MRIH.internshipFinder.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "education")
public class Education {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public long id;
    private String etablissement;
    private  String diplome;
    private String specialisation;
    private String date_de_diplomation;
    @ManyToOne
    @JoinColumn(name = "etudiant_id")
    private Etudiant etudiant;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }

    public Education(String etablissement, String diplome, String specialisation, String date_de_diplomation, Etudiant etudiant) {
        this.etablissement = etablissement;
        this.diplome = diplome;
        this.specialisation = specialisation;
        this.date_de_diplomation = date_de_diplomation;
        this.etudiant=etudiant;
    }

    public Education() {

    }

    public String getEtablissement() {
        return etablissement;
    }

    public void setEtablissement(String etablissement) {
        this.etablissement = etablissement;
    }

    public String getDiplome() {
        return diplome;
    }

    public void setDiplome(String diplome) {
        this.diplome = diplome;
    }

    public String getSpecialisation() {
        return specialisation;
    }

    public void setSpecialisation(String specialisation) {
        this.specialisation = specialisation;
    }

    public String getDate_de_diplomation() {
        return date_de_diplomation;
    }

    public void setDate_de_diplomation(String date_de_diplomation) {
        this.date_de_diplomation = date_de_diplomation;
    }
}
