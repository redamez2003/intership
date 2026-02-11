package com.MRIH.internshipFinder.DTO.Request;

public class DeleteEtudiantRequest {
    private String email;


    public DeleteEtudiantRequest() {
    }

    public DeleteEtudiantRequest(String email) {
        this.email = email;

    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


}
