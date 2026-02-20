package sn.alpha.l2gl.app;
import sn.alpha.l2gl.app.model.Etudiant;
import sn.alpha.l2gl.app.model.Module;
import sn.alpha.l2gl.app.model.Note;

public class Main {

    public static void main(String[] args) {

        System.out.println("TD2 OK - Java fonctionne");
        System.out.println("----------------------------");
        /*Conclusion 1
        javac compile .java en .class.
        java exécute le .class.
        JVM interprète le bytecode, rendant Java portable.
        Différence avec JS : JS s’exécute directement, pas de JVM. */
        // Création avec 2 paramètres
        Etudiant e1 = new Etudiant("2026-001", "Awa");

        // Création avec constructeur surchargé
        Etudiant e2 = new Etudiant("2026-002");

        // Affichage
        System.out.println(e1);
        System.out.println(e2);

        System.out.println("----------------------------");
        /*
        Conclusion 4
        Classe = modèle (Etudiant).
        Objet = instance concrète (e1, e2).
         */
        // Test d'un cas invalide
        try {
            Etudiant e3 = new Etudiant("", "Moussa");
        } catch (IllegalArgumentException ex) {
            System.out.println("Erreur détectée : " + ex.getMessage());
        }
        /*
        Conclusion 5
        private + setters validés protègent l’objet.
        Empêche les états incohérents (ex : matricule vide exception).
        */
        System.out.println("----------------------------");

        // Affichage compteur
        System.out.println("Nombre d'étudiants créés : " + Etudiant.getCompteur());

        // Création des modules
        Module m1 = new Module("JAVA", "Programmation Java", 2.0);
        Module m2 = new Module("UML", "Modélisation"); // coefficient = 1.0 par défaut

        // Affichage des modules
        System.out.println(m1);
        System.out.println(m2);

        /*
        Conclusion 7
        Valider dans le constructeur garantit que l’objet est toujours correct dès sa création.
        Cela empêche d’avoir des modules avec un code vide, un libellé vide ou un coefficient ≤ 0, donc moins d’erreurs à l’usage.
        */
       // Création d'une note valide
        Note n1 = new Note(e1, m1, 17.5);
        System.out.println(n1);
        System.out.println("Points calculés : " + n1.points());

        // Test d'une note invalide
        try {
        Note n2 = new Note(e2, m2, 25); // doit lever une exception
        } catch (IllegalArgumentException ex) {
        System.out.println("Erreur détectée : " + ex.getMessage());
        }
        /*
        Conclusion 9
        Override = redéfinir une méthode héritée d’une classe parente (ici Object) pour qu’elle fasse ce que tu veux.
        toString() aide au debug et à l’affichage clair, car au lieu d’afficher l’adresse mémoire de l’objet, on voit ses informations lisibles.
        */

        // Bilan final
        System.out.println("--------------------------------");
        System.out.println("BILAN TD2:");
        System.out.println("Etudiants créés : " + Etudiant.getCompteur());
        System.out.println("Dernière note : " + n1.getValeur() + "/20");
        System.out.println("Points (coeff) : " + n1.points());
    }
}