/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mastermind.console;

import java.util.Random;
import java.util.Scanner;
import mastermind.modele.Combinaison;
import mastermind.modele.Essai;
import mastermind.modele.Partie;


/**
 *
 * @author kyllian
 */
public class MainConsole {public static void main(String[] args) {
        // 1. Choisir le secret au démarrage
        boolean demo = args.length > 0
                && (args[0].equals("-demo") || args[0].equals("–demo"));
        Combinaison secret;
        if (demo) {
            secret = new Combinaison("RBRV");
        } else {
            secret = Combinaison.tirer(new Random());
        }

        Partie partie = new Partie(secret);
        Scanner clavier = new Scanner(System.in);

        // 2. Boucle de jeu
        while (true) {
            // Au début de chaque tour : plateau complet et nombre d'essais
            afficherPlateau(partie);
            System.out.println("Essais utilises : " + partie.getNombreEssais()
                    + " / " + Partie.MAX_ESSAIS);

            // Fin de partie : message, secret, puis on quitte la boucle
            if (partie.estTerminee()) {
                if (partie.getEtat().equals("gagnee")) {
                    System.out.println("Victoire en " + partie.getNombreEssais() + " essai(s) !");
                } else {
                    System.out.println("Perdu !");
                }
                System.out.println("Le secret etait : " + partie.getSecretRevele());
                break;
            }

            // Demander une proposition
            System.out.println("Couleurs : R (Rouge), B (Bleu), V (Vert), J (Jaune), O (Orange), M (Mauve)");
            System.out.print("Votre proposition (4 couleurs) : ");
            if (!clavier.hasNextLine()) {
                System.out.println();
                System.out.println("Entree fermee, fin du programme.");
                break;
            }
            String saisie = clavier.nextLine();

            if (!partie.proposer(saisie)) {
                System.out.println("Entrez quatre couleurs parmi R, B, V, J, O, M");
            }
            System.out.println();
        }
        clavier.close();
    }

    /** Affiche l'en-tête puis les dix lignes du plateau. */
    public static void afficherPlateau(Partie partie) {
        System.out.println("Essai   Proposition   BP   MP");
        for (int i = 0; i < Partie.MAX_ESSAIS; i++) {
            if (i < partie.getNombreEssais()) {
                afficherLigne(i + 1, partie.getEssai(i));
            } else {
                afficherLigne(i + 1, null);
            }
        }
    }

    /** Affiche une ligne du plateau. Si essai vaut null, la ligne est libre. */
    static void afficherLigne(int numero, Essai essai) {
        String ligne = String.format("%5d   ", numero);
        if (essai == null) {
            ligne = ligne + ".  .  .  .     -    -";
        } else {
            for (int i = 0; i < 4; i++) {
                ligne = ligne + essai.getProposition().couleurA(i) + "  ";
            }
            ligne = ligne + String.format("   %d    %d",
                    essai.getResultat().getBienPlaces(),
                    essai.getResultat().getMalPlaces());
        }
        System.out.println(ligne);
    }
}