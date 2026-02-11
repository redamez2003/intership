package com.MRIH.internshipFinder.DTO.Response;

public class RegisterResponse {
    private Long id;
    private String nom_complet;
    private String email;

    public RegisterResponse(Long id, String fullName, String email) {
        this.id = id;
        this.nom_complet = fullName;
        this.email = email;
    }


    public Long getId() {
        return id;
    }

    public String getFullName() {
        return nom_complet;
    }

    public String getEmail() {
        return email;
    }
}
