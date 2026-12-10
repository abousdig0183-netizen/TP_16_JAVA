package com.example.annotations;

import java.lang.reflect.Method;
import java.util.Date;

/**
 * Proxy de journalisation : exécute une méthode par réflexion
 * et, si elle est annotée @Loggable, affiche l'heure d'appel
 * ainsi que la durée d'exécution.
 */
public class LoggerProxy {

    // obj : objet cible ; methodName : nom de la méthode à appeler ;
    // parameterTypes : types des paramètres (aucun ici)
    public Object invoke(Object obj, String methodName,
                         Class<?>... parameterTypes) throws Exception {

        // Recherche de la méthode publique par son nom
        Method method = obj.getClass().getMethod(
            methodName, parameterTypes
        );

        // Autorise l'accès à la méthode
        method.setAccessible(true);

        // Vérifier la présence de @Loggable
        Loggable loggable = method.getAnnotation(Loggable.class);

        // Sans annotation : exécution directe, sans journalisation
        if (loggable == null) {
            return method.invoke(obj);
        }

        // Heure de début
        long debut = System.currentTimeMillis();

        // Affichage du préfixe et de l'heure d'appel
        System.out.println("[" + loggable.prefix() + "]");
        System.out.println("Heure d'appel : " + new Date(debut));

        try {
            // Appel de la méthode
            return method.invoke(obj);

        } finally {
            // Le bloc finally s'exécute même en cas d'exception

            // Heure de fin
            long fin = System.currentTimeMillis();

            // Calcul de la durée
            long duree = fin - debut;

            System.out.println("Durée d'exécution : "
                               + duree + " ms");
            System.out.println("-------------------------");
        }
    }
}
