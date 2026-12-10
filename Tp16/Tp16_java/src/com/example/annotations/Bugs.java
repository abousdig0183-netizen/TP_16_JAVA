package com.example.annotations;

import java.lang.annotation.*;

/**
 * Annotation conteneur de @Bug : nécessaire pour utiliser
 * une annotation répétable (plusieurs @Bug sur une même classe).
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Bugs {

    // Tableau contenant toutes les annotations @Bug répétées
    Bug[] value();
}
