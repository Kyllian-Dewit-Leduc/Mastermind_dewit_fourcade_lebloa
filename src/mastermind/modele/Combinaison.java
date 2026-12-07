package mastermind.modele;

import java.util.Random;

/**
 * Une combinaison de quatre pions ordonnés, par exemple "RBRV".
 */
public class Combinaison {

    /** Les six couleurs du jeu : Rouge, Bleu, Vert, Jaune, Orange, Mauve. */
    public static final String COULEURS = "RBVJOM";

    private final String code;

    /** Précondition : code déjà normalisé et valide (4 lettres parmi COULEURS). */
    public Combinaison(String code) {
        this.code = code;
    }

    /** Retourne les quatre lettres dans leur ordre. */
    public String getCode() {
        return code;
    }

    /** Retourne la lettre à la position donnée (de 0 à 3). */
    public String couleurA(int position) {
        return code.substring(position, position + 1);
    }

    /** Enlève les espaces et met en majuscules. Pour null, retourne "". */
    public static String normaliser(String saisie) {
        if (saisie == null) {
            return "";
        }
        return saisie.replace(" ", "").toUpperCase();
    }

    /** Vrai si la saisie contient exactement quatre couleurs autorisées. */
    public static boolean estValide(String saisie) {
        String s = normaliser(saisie);
        if (s.length() != 4) {
            return false;
        }
        for (int i = 0; i < 4; i++) {
            String lettre = s.substring(i, i + 1);
            if (COULEURS.indexOf(lettre) == -1) {
                return false;
            }
        }
        return true;
    }

    /** Tire une combinaison au hasard (les répétitions sont autorisées). */
    public static Combinaison tirer(Random hasard) {
        String resultat = "";
        for (int i = 0; i < 4; i++) {
            int position = hasard.nextInt(COULEURS.length());
            resultat = resultat + COULEURS.charAt(position);
        }
        return new Combinaison(resultat);
    }
}
