package com.example.annotations;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

/**
 * Annotation @Loggable : marque les méthodes dont l'exécution
 * doit être journalisée par LoggerProxy.
 */
// Disponible à l'exécution pour la réflexion
@Retention(RetentionPolicy.RUNTIME)
// Applicable uniquement aux méthodes
@Target(ElementType.METHOD)
public @interface Loggable {

    // Préfixe affiché dans le journal (par défaut "LOG")
    String prefix() default "LOG";
}
