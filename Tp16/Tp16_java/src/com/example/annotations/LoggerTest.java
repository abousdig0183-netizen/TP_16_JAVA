package com.example.annotations;

/**
 * Classe de test : montre l'utilisation de AnnotationProcessor
 * et de LoggerProxy sur la classe Service.
 */
public class LoggerTest {

    public static void main(String[] args) throws Exception {

        // Instance de la classe à tester
        Service service = new Service();

        // Création du proxy de journalisation
        LoggerProxy proxy = new LoggerProxy();

        // Détecter les méthodes annotées
        AnnotationProcessor.traiter(Service.class);

        // Exécuter les méthodes via LoggerProxy
        proxy.invoke(service, "effectuerTache");

        proxy.invoke(service, "afficherMessage");
    }
}
