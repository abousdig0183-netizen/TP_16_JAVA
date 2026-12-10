package com.example.annotations;

/**
 * Classe de démonstration utilisant les annotations personnalisées
 * @Author (sur la classe) et @Log (sur une méthode).
 */
// Annotation de classe : renseigne l'auteur et la date
@Author(name = "Jean Dupont", date = "2024-05-20")
public class AnnotatedClass {

    // Méthode simple qui affiche une information
    public void afficherInfo() {
        System.out.println("Classe annotée par @Author");
    }

    // Méthode annotée avec @Log (message personnalisé + mode verbose activé)
    @Log(message = "Initialisation", verbose = true)
    public void init() {
        System.out.println("Init...");
    }

    // Point d'entrée du programme
    public static void main(String[] args) {

        // Création d'une instance de la classe
        AnnotatedClass obj = new AnnotatedClass();

        // Appel des méthodes
        obj.afficherInfo();
        obj.init();
    }
}
