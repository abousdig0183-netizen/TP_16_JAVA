package com.example.annotations;

/**
 * Démonstration des annotations standard de Java :
 * @Deprecated et @Override.
 */
public class StandardAnnotationsDemo {

    // @Deprecated : indique que la méthode est obsolète
    // (le compilateur émet un avertissement lors de son utilisation)
    @Deprecated
    public void ancienneMethode() {
        System.out.println("Méthode obsolète");
    }

    // @Override : vérifie à la compilation que l'on redéfinit bien
    // une méthode de la classe parente (ici Object.toString())
    @Override
    public String toString() {
        return "StandardAnnotationsDemo";
    }

    // Point d'entrée du programme
    public static void main(String[] args) {

        // Création d'une instance
        StandardAnnotationsDemo demo = new StandardAnnotationsDemo();

        // Appel de la méthode obsolète
        demo.ancienneMethode();

        // Affichage de l'objet (appelle toString())
        System.out.println(demo);
    }
}
