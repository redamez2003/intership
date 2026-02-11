package com.MRIH.internshipFinder.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "langue")
public class Langue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String langue;
    private String niveau;
    @ManyToOne
    @JoinColumn(name = "etudiant_id")
    private Etudiant etudiant;

    public void setId(long id) {
        this.id = id;
    }

    public String getLangue() {
        return langue;
    }

    public void setLangue(String langue) {
        this.langue = langue;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }

    public Langue(int id, String langue, String niveau) {
        this.id = id;
        this.langue = langue;
        this.etudiant=etudiant;
        this.niveau=niveau;
    }

    public Langue(String langue, String niveau, Etudiant etudiant) {
    this.langue=langue;
    this.niveau=niveau;
    this.etudiant=etudiant;
    }

    public String getNiveau() {
        return niveau;
    }

    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }

    public Langue() {

    }

    public long getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLibelle() {
        return langue;
    }

    public void setLibelle(String langue) {
        this.langue = langue;
    }
}
