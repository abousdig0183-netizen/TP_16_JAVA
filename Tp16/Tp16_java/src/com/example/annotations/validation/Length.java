package com.example.annotations.validation;

import java.lang.annotation.*;

/**
 * Annotation de validation @Length : contrôle la longueur
 * d'une chaîne de caractères.
 */
// Disponible à l'exécution
@Retention(RetentionPolicy.RUNTIME)
// Applicable uniquement aux champs (attributs)
@Target(ElementType.FIELD)
public @interface Length {

    // Longueur minimale autorisée
    int min() default 0;

    // Longueur maximale autorisée
    int max() default Integer.MAX_VALUE;

    // Message d'erreur retourné si la validation échoue
    String message() default "Longueur invalide";

}
