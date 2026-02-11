package com.MRIH.internshipFinder.Model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
@Entity
@Table(name = "favorite")
public class Favorite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public void setId(Long id) {
        this.id = id;
    }

    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }

    public void setOffre(Offre offre) {
        this.offre = offre;
    }

    public void setDateAdd(LocalDateTime dateAdd) {
        this.dateAdd = dateAdd;
    }

    @ManyToOne
    @JoinColumn(name = "etudiant_id", nullable = false)
    private Etudiant etudiant;

    @ManyToOne
    @JoinColumn(name = "offre_id", nullable = false)
    private Offre offre;

    private LocalDateTime dateAdd;

    public Favorite() {}

    public Favorite(Etudiant etudiant, Offre offre) {
        this.etudiant = etudiant;
        this.offre = offre;
        this.dateAdd = LocalDateTime.now();
    }

    public Long getId() { return id; }

    public Etudiant getEtudiant() { return etudiant; }

    public Offre getOffre() { return offre; }

    public LocalDateTime getDateAdd() { return dateAdd; }


}
