package sn.alpha.l2gl.app.model;

public class Etudiant {

    private String matricule;
    private String nom;

    private static int compteur = 0;

    // Constructeur principal
    public Etudiant(String matricule, String nom) {

        if (matricule == null || matricule.isBlank()) {
            throw new IllegalArgumentException("Matricule invalide");
        }

        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Nom invalide");
        }

        this.matricule = matricule;
        this.nom = nom;
        compteur++;
    }

    // Constructeur surcharger
    public Etudiant(String matricule) {
        this(matricule, "Inconnu");
    }
    /*
    Conclusion 6
    La surcharge permet plusieurs façons de créer un objet.
    this(...) évite de répéter le code du constructeur principal.
    Moins de duplication → moins de bugs et validations centralisées
    */

    public String getMatricule() {
        return matricule;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Nom invalide");
        }
        this.nom = nom;
    }

    // Compteur
    public static int getCompteur() {
        return compteur;
    }

    // toString
    @Override
    public String toString() {
        return "Etudiant{matricule=" + matricule + ", nom=" + nom + "}";
    }
}