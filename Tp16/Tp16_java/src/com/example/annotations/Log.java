package com.example.annotations;

// Imports nécessaires pour définir une annotation personnalisée
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Annotation personnalisée @Log : marque une méthode dont l'appel
 * doit être tracé, avec un message et un mode détaillé optionnel.
 */
// Disponible à l'exécution (réflexion)
@Retention(RetentionPolicy.RUNTIME)
// METHOD : applicable uniquement sur les méthodes
@Target(ElementType.METHOD)
public @interface Log {

    // Message à afficher lors de l'appel de la méthode
    String message() default "Méthode appelée";

    // Si true, active un affichage détaillé
    boolean verbose() default false;
}
