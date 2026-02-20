package sn.alpha.l2gl.app.model;

public class Note {

    private Etudiant etudiant;
    private Module module;
    private double valeur;

    // Constructeur avec validation
    public Note(Etudiant etudiant, Module module, double valeur) {

        if (etudiant == null) {
            throw new IllegalArgumentException("Etudiant ne peut pas être null");
        }
        if (module == null) {
            throw new IllegalArgumentException("Module ne peut pas être null");
        }
        if (valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("La note doit être entre 0 et 20");
        }

        this.etudiant = etudiant;
        this.module = module;
        this.valeur = valeur;
    }

    // Getters
    public Etudiant getEtudiant() {
        return etudiant;
    }

    public Module getModule() {
        return module;
    }

    public double getValeur() {
        return valeur;
    }

    public void setValeur(double valeur) {
        if (valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("La note doit être entre 0 et 20");
        }
        this.valeur = valeur;
    }

    // Méthode points
    public double points() {
        return valeur * module.getCoefficient();
    }

    // toString
    @Override
    public String toString() {
        return "Note{etudiant=" + etudiant.getMatricule() +
                ", module=" + module.getCode() +
                ", valeur=" + valeur +
                ", points=" + points() + "}";

                /*
                Conclusion 8 : différence entre primitive et références
                double valeur → primitive, stocke directement la valeur numérique.
                Etudiant et Module → références, elles pointent vers des objets existants en mémoire.
                Les références permettent de lier des objets ensemble, alors que la primitive contient juste la donnée.
                */
    }
}