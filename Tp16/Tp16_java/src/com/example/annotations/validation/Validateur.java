package com.example.annotations.validation;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/**
 * Validateur générique : analyse par réflexion les champs d'un objet
 * et vérifie les contraintes @NotNull et @Length.
 */
public class Validateur {

    // Retourne la liste des erreurs de validation (vide si l'objet est valide)
    public List<String> valider(Object obj) {

        // Liste qui accumule les messages d'erreur
        List<String> erreurs = new ArrayList<>();

        // Récupération de la classe de l'objet
        Class<?> clazz = obj.getClass();

        // Parcours de tous les champs déclarés (y compris privés)
        for (Field field : clazz.getDeclaredFields()) {

            Object value = null;

            try {
                // Autorise l'accès aux champs privés
                field.setAccessible(true);
                // Lecture de la valeur du champ
                value = field.get(obj);

            } catch (IllegalAccessException e) {
                erreurs.add("Accès refusé au champ " + field.getName());
                // Passe au champ suivant
                continue;
            }

            // Vérification @NotNull
            if (field.isAnnotationPresent(NotNull.class)) {

                // Erreur si la valeur est nulle
                if (value == null) {
                    NotNull notNull = field.getAnnotation(NotNull.class);
                    erreurs.add(notNull.message());
                }
            }

            // Vérification @Length (uniquement pour les chaînes de caractères)
            if (field.isAnnotationPresent(Length.class)
                    && value instanceof String) {

                Length length = field.getAnnotation(Length.class);
                String strValue = (String) value;

                // Erreur si la longueur est hors des bornes min/max
                if (strValue.length() < length.min()
                        || strValue.length() > length.max()) {

                    erreurs.add(length.message()
                            + " (champ: " + field.getName() + ")");
                }
            }
        }

        // Liste des erreurs trouvées
        return erreurs;
    }
}
