package com.example.annotations.validation;

import java.lang.annotation.*;

/**
 * Annotation de validation @NotNull : le champ ne doit pas être nul.
 */
// Disponible à l'exécution
@Retention(RetentionPolicy.RUNTIME)
// Applicable uniquement aux champs (attributs)
@Target(ElementType.FIELD)
public @interface NotNull {

    // Message d'erreur retourné si la validation échoue
    String message() default "Ce champ ne peut pas être nul";

}
