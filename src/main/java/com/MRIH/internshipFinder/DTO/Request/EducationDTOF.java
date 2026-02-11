package com.MRIH.internshipFinder.DTO.Request;

public class EducationDTOF {
    private Long id;
    private String etablissement;
    private  String diplome;
    private String specialisation;
    private String date_de_diplomation;

    public EducationDTOF(Long id, String etablissement, String diplome, String specialisation, String date_de_diplomation) {
        this.id = id;
        this.etablissement = etablissement;
        this.diplome = diplome;
        this.specialisation = specialisation;
        this.date_de_diplomation = date_de_diplomation;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
