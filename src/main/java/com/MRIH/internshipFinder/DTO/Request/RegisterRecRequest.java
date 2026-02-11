package com.MRIH.internshipFinder.DTO.Request;

public class RegisterRecRequest {
    private String libelle;
    private String sitweb;
    private String typaabonnement;
    private String domaine;
    private String tailleentrep;
    private String tel;
    private String email;
    private String password;
    private String confirmPassword;

    public RegisterRecRequest(String libelle, String sitweb, String typaabonnement, String domaine, String tailleentrep, String tel, String email, String password, String confirmPassword) {
        this.libelle = libelle;
        this.sitweb = sitweb;
        this.typaabonnement = typaabonnement;
        this.domaine = domaine;
        this.tailleentrep = tailleentrep;
        this.tel = tel;
        this.email = email;
        this.password = password;
        this.confirmPassword = confirmPassword;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getSitweb() {
        return sitweb;
    }

    public void setSitweb(String sitweb) {
        this.sitweb = sitweb;
    }

    public String getTypaabonnement() {
        return typaabonnement;
    }

    public void setTypaabonnement(String typaabonnement) {
        this.typaabonnement = typaabonnement;
    }

    public String getDomaine() {
        return domaine;
    }

    public void setDomaine(String domaine) {
        this.domaine = domaine;
    }

    public String getTailleentrep() {
        return tailleentrep;
    }

    public void setTailleentrep(String tailleentrep) {
        this.tailleentrep = tailleentrep;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }
}
