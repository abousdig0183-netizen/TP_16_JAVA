package com.example.annotations;

/**
 * Classe de service contenant des méthodes annotées avec @Loggable.
 */
public class Service {

    // Méthode journalisée avec le préfixe "SERVICE"
    @Loggable(prefix = "SERVICE")
    public void effectuerTache() {

        System.out.println("Exécution de la tâche...");

        try {
            // Simulation d'un traitement long (1 seconde)
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            // Restaure l'état d'interruption du thread
            Thread.currentThread().interrupt();
        }
    }

    // Méthode journalisée avec le préfixe par défaut ("LOG")
    @Loggable
    public void afficherMessage() {
        System.out.println("Bonjour !");
    }
}
