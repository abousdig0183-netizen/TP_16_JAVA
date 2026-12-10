package com.example.annotations;

import java.lang.annotation.*;

/**
 * Annotation @Bug : décrit un bug connu sur une classe.
 */
// Repeatable : permet de placer plusieurs @Bug sur le même élément,
// regroupés dans le conteneur @Bugs
@Repeatable(Bugs.class)
// Conservée à l'exécution
@Retention(RetentionPolicy.RUNTIME)
// Applicable aux classes
@Target(ElementType.TYPE)
public @interface Bug {

    // Identifiant du bug (obligatoire)
    int id();

    // Description du bug (obligatoire)
    String description();

    // Statut du bug (par défaut "OPEN")
    String status() default "OPEN";
}
