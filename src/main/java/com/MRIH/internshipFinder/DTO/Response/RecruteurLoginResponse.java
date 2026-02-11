package com.MRIH.internshipFinder.DTO.Response;

import com.MRIH.internshipFinder.Model.Recruteur;

public class RecruteurLoginResponse {
    private String message;
    private boolean success;
    private String token;
    private String email;
    private String libelle; // company name
    private String domaine; // business domain
    private String tel;     // phone number

    // Constructor for simple message response
    public RecruteurLoginResponse(String message, boolean success) {
        this.message = message;
        this.success = success;
    }

    // Constructor for successful login with token
    public RecruteurLoginResponse(String email, String token) {
        this.email = email;
        this.token = token;
        this.success = true;
        this.message = "Login successful";
    }

    // Constructor with full recruiter details and token
    public RecruteurLoginResponse(Recruteur recruteur, String token) {
        this.email = recruteur.getEmail();
        this.token = token;
        this.libelle = recruteur.getLibelle();
        this.domaine = recruteur.getDomaine();
        this.tel = recruteur.getTel();
        this.success = true;
        this.message = "Login successful";
    }

    // Getters and setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getDomaine() {
        return domaine;
    }

    public void setDomaine(String domaine) {
        this.domaine = domaine;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }
}