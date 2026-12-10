package com.example.annotations.validation;

import java.util.List;

/**
 * Classe de test du Validateur avec trois utilisateurs différents.
 */
public class ValidationTest {

    public static void main(String[] args) {

        // Création du validateur
        Validateur validateur = new Validateur();

        // Cas 1 : Utilisateur valide
        Utilisateur u1 = new Utilisateur(
            "Alice",
            "alice@example.com",
            "password123"
        );

        List<String> erreurs1 = validateur.valider(u1);

        // Affiche true si aucune erreur
        System.out.println("Utilisateur 1 valide: " + erreurs1.isEmpty());


        // Cas 2 : Nom trop court (2 caractères < minimum 3)
        Utilisateur u2 = new Utilisateur(
            "Al",
            "al@example.com",
            "password123"
        );

        List<String> erreurs2 = validateur.valider(u2);

        System.out.println("Erreurs pour u2: " + erreurs2);


        // Cas 3 : Email nul (viole @NotNull)
        Utilisateur u3 = new Utilisateur(
            "Bob",
            null,
            "password123"
        );

        List<String> erreurs3 = validateur.valider(u3);

        System.out.println("Erreurs pour u3: " + erreurs3);
    }
}
