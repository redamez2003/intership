package com.MRIH.internshipFinder.DTO.Response;

public class RegisterRecResponse {
    private Long id;
    private String libelle;
    private String email;
    private String domaine;
    private String tailleentrep;
    private String sitweb;
    private String typaabonnement;
    private String tel;

    public RegisterRecResponse(Long id, String libelle, String email, String domaine, String tailleentrep, String sitweb, String typaabonnement, String tel) {
        this.id = id;
        this.libelle = libelle;
        this.email = email;
        this.domaine = domaine;
        this.tailleentrep = tailleentrep;
        this.sitweb = sitweb;
        this.typaabonnement = typaabonnement;
        this.tel = tel;
    }

    // Ajoutez ces getters (obligatoires pour la sérialisation JSON)
    public Long getId() { return id; }
    public String getLibelle() { return libelle; }
    public String getEmail() { return email; }
    public String getDomaine() { return domaine; }
    public String getTailleentrep() { return tailleentrep; }
    public String getSitweb() { return sitweb; }
    public String getTypaabonnement() { return typaabonnement; }
    public String getTel() { return tel; }
}