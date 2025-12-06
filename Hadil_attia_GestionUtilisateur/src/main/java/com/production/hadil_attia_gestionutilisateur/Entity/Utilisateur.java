package com.production.hadil_attia_gestionutilisateur.Entity;

import jakarta.persistence.Id;

import java.util.Date;

public class Utilisateur {

    @Id
    private long id;
private String nom;
private String email;
private int telephone;
private Date dateDeCreation;
private Statut StautDecompte;


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getTelephone() {
        return telephone;
    }

    public void setTelephone(int telephone) {
        this.telephone = telephone;
    }

    public Date getDateDeCreation() {
        return dateDeCreation;
    }

    public void setDateDeCreation(Date dateDeCreation) {
        this.dateDeCreation = dateDeCreation;
    }

    public Statut getStautDecompte() {
        return StautDecompte;
    }

    public void setStautDecompte(Statut stautDecompte) {
        StautDecompte = stautDecompte;
    }
}
