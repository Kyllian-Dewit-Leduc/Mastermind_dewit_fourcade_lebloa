/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

import java.util.ArrayList;

/**
 *
 * @author leblo
 */
public class Partie { /**
     * Nombre maximal d'essais autorisés.
     */
    public static final int MAX_ESSAIS = 10;

    private final Combinaison secret;
    private final ArrayList<Essai> essais;
    private String etat;

    /**
     * Crée une partie avec le secret donné, une liste vide et l'état « en cours
     * ».
     */
    public Partie(Combinaison secret) {
        this.secret = secret;
        this.essais = new ArrayList<Essai>();
        this.etat = "en cours";
    }

    /**
     * Joue une proposition. Retourne false (sans rien modifier) si la partie
     * est terminée ou si la saisie est invalide. Sinon ajoute une ligne et
     * retourne true.
     */
    public boolean proposer(String saisie) {
        if (estTerminee() || !Combinaison.estValide(saisie)) {
            return false;
        }

        Combinaison proposition = new Combinaison(Combinaison.normaliser(saisie));
        Resultat resultat = Evaluateur.evaluer(secret, proposition);
        essais.add(new Essai(proposition, resultat));

        // On décide après l'enregistrement : d'abord la victoire, puis la défaite
        if (resultat.getBienPlaces() == 4) {
            etat = "gagnee";
        } else if (getNombreEssais() == MAX_ESSAIS) {
            etat = "perdue";
        }
        return true;
    }

    /**
     * Nombre d'essais déjà joués.
     */
    public int getNombreEssais() {
        return essais.size();
    }

    /**
     * Retourne l'essai à la position i (0 pour le premier).
     */
    public Essai getEssai(int i) {
        return essais.get(i);
    }

    /**
     * Retourne "en cours", "gagnee" ou "perdue".
     */
    public String getEtat() {
        return etat;
    }

    /**
     * Vrai si la partie est gagnée ou perdue.
     */
    public boolean estTerminee() {
        return etat.equals("gagnee") || etat.equals("perdue");
    }

    /**
     * Retourne "? ? ? ?" pendant la partie, puis le secret à la fin.
     */
    public String getSecretRevele() {
        if (!estTerminee()) {
            return "? ? ? ?";
        }
        return secret.getCode();
    }
    
}
