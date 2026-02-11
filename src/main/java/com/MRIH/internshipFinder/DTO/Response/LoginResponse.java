package com.MRIH.internshipFinder.DTO.Response;

import org.springframework.security.core.userdetails.UserDetails;

public class LoginResponse {
    private long id;
    private String email;
    private String fullName;
    private String token;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    // Constructeur modifié
    public LoginResponse(long id,String email, String fullName, String token) {
        this.id=id;
        this.email = email;
        this.fullName = fullName;
        this.token = token;
    }

    // Getters
    public String getEmail() { return email; }
    public String getFullName() { return fullName; }
    public String getToken() { return token; }
}