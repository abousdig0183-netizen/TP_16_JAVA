package com.example.annotations.validation;

/**
 * Classe modèle Utilisateur dont les champs sont validés
 * grâce aux annotations @NotNull et @Length.
 */
public class Utilisateur {

    // Nom : obligatoire, entre 3 et 50 caractères
    @NotNull
    @Length(min = 3, max = 50)
    private String nom;

    // Email : obligatoire
    @NotNull
    private String email;

    // Mot de passe : au moins 8 caractères
    @Length(min = 8)
    private String motDePasse;

    // Constructeur
    public Utilisateur(String nom, String email, String motDePasse) {
        this.nom = nom;
        this.email = email;
        this.motDePasse = motDePasse;
    }

    // Getters et Setters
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

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }
}
