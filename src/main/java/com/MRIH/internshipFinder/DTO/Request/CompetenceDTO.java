package com.MRIH.internshipFinder.DTO.Request;

import com.MRIH.internshipFinder.Model.Competence;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CompetenceDTO {
    @JsonProperty("libelle")

    private String libelle;

    public CompetenceDTO() {}

    public CompetenceDTO(String libelle) {
        this.libelle = libelle;
    }

    public CompetenceDTO(Competence competence) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }
}
