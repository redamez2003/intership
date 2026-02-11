package com.MRIH.internshipFinder.DTO.Request;

public class LangueDTO {

    private String langue;
    private String niveau;

    public LangueDTO(String langue, String niveau) {
        this.langue = langue;
        this.niveau = niveau;
    }




    public String getLangue() {
        return langue;
    }

    public void setLangue(String langue) {
        this.langue = langue;
    }

    public String getNiveau() {
        return niveau;
    }

    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }
}
