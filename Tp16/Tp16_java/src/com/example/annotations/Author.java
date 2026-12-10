package com.example.annotations;

// Imports nécessaires pour définir une annotation personnalisée
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Annotation personnalisée @Author : indique l'auteur d'une classe
 * ainsi que la date de création.
 */
// RUNTIME : l'annotation reste disponible à l'exécution (lisible par réflexion)
@Retention(RetentionPolicy.RUNTIME)
// TYPE : l'annotation ne peut être placée que sur une classe/interface/enum
@Target(ElementType.TYPE)
public @interface Author {

    // Nom de l'auteur (valeur par défaut : "Anonyme")
    String name() default "Anonyme";

    // Date de création (valeur par défaut : "2023-01-01")
    String date() default "2023-01-01";
}
