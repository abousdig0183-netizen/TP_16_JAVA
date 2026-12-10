package com.example.annotations;

import java.lang.reflect.Method;

/**
 * Processeur d'annotations : parcourt une classe par réflexion
 * et affiche les méthodes annotées avec @Loggable.
 */
public class AnnotationProcessor {

    public static void traiter(Class<?> clazz) {

        // Parcours de toutes les méthodes déclarées dans la classe
        for (Method method : clazz.getDeclaredMethods()) {

            // Ne traiter que les méthodes portant @Loggable
            if (method.isAnnotationPresent(Loggable.class)) {

                // Récupération de l'annotation pour lire ses valeurs
                Loggable loggable =
                    method.getAnnotation(Loggable.class);

                // Affichage du nom de la méthode
                System.out.println(
                    "Méthode : " + method.getName()
                );

                // Affichage du préfixe défini dans l'annotation
                System.out.println(
                    "Prefix : " + loggable.prefix()
                );

                System.out.println("-------------------");
            }
        }
    }
}
