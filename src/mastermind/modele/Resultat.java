package mastermind.modele;

/**
 * Résultat d'un essai : nombre de bien placés (BP) et de mal placés (MP).
 */
public class Resultat {

    private final int bienPlaces;
    private final int malPlaces;

    public Resultat(int bienPlaces, int malPlaces) {
        this.bienPlaces = bienPlaces;
        this.malPlaces = malPlaces;
    }

    /** Nombre de pions de la bonne couleur à la bonne position. */
    public int getBienPlaces() {
        return bienPlaces;
    }

    /** Nombre de pions de la bonne couleur à une autre position. */
    public int getMalPlaces() {
        return malPlaces;
    }
}
