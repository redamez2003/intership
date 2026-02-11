package com.MRIH.internshipFinder.Model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "search")
public class Search {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String query;

    @ManyToOne
    @JoinColumn(name = "etudiant_id", nullable = false)
    private Etudiant etudiant;

    private LocalDate date;

    public Search(Long id, String query, Etudiant etudiant, LocalDate date) {
        this.id = id;
        this.query = query;
        this.etudiant = etudiant;
        this.date = date;
    }

    public Search() {}

    public String getQuery() { return query; }
    public void setQuery(String query) { this.query = query; }

    public Etudiant getEtudiant() { return etudiant; }
    public void setEtudiant(Etudiant etudiant) { this.etudiant = etudiant; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
}
