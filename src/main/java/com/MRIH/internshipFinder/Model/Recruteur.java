package com.MRIH.internshipFinder.Model;

import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.stream.Collectors;

@Entity
@Table(name = "recruteur")
public class Recruteur implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "libelle")
    private String libelle;

    @Column(name = "portfolio")
    private String sitweb;

    @Column(name = "typaabonnement")
    private String typaabonnement;

    @Column(name = "domaine")
    private String domaine;

    @Column(name = "tailleentrep")
    private String tailleentrep;

    @Column(name = "tel")
    private String tel;

    @Column(name = "email")
    private String email;

    @Column(name = "password")
    private String password;

    @Column(name = "role")
    private String role;

    @Column(name = "addrss")
    private String addrss;

    @Column(name = "dateinsc")
    private String dateinsc;

    // Getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getAddrss() {
        return addrss;
    }

    public void setAddrss(String addrss) {
        this.addrss = addrss;
    }

    public String getDateinsc() {
        return dateinsc;
    }

    public void setDateinsc(String dateinsc) {
        this.dateinsc = dateinsc;
    }

    // Implémentation de UserDetails
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return null;
    }

    @Override
    public String getUsername() {
        // On retourne ici l'email comme nom d'utilisateur
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        // À ajuster selon ta logique, ici nous supposons que l'on a un compte actif
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        // Par défaut, on suppose que le compte n'est pas verrouillé
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        // Ici aussi, on considère que les informations de connexion ne sont pas expirées
        return true;
    }

    @Override
    public boolean isEnabled() {
        // Supposons ici que l'utilisateur est activé par défaut
        return true;
    }
}
