package com.example.annotations;

/**
 * Classe de démonstration d'une annotation répétable :
 * deux annotations @Bug sont appliquées sur la même classe.
 */
// Premier bug : encore ouvert
@Bug(id = 1, status = "OPEN",
     description = "Erreur de connexion")

// Deuxième bug : déjà corrigé
@Bug(id = 2, status = "FIXED",
     description = "Erreur de calcul")

public class BuggyClass {
    // Classe volontairement vide : seule la présence des annotations compte
}
