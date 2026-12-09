/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mastermind.console;
import java.util.ArrayList;
import mastermind.modele.Combinaison;
import mastermind.modele.Essai;
import mastermind.modele.Evaluateur;
import mastermind.modele.Resultat;


/**
 *
 * @author kyllian
 */
public class MainConsole {

    public static void main(String[] args) {
        // Démonstration du jalon 3 (remplacée par le vrai jeu au jalon 5)
        Combinaison secret = new Combinaison("RBRV");
        ArrayList<Essai> liste = new ArrayList<Essai>();
        String[] codes = {"JJOO", "RRRR", "BRRR"};

        for (int i = 0; i < codes.length; i++) {
            Combinaison proposition = new Combinaison(codes[i]);
            Resultat resultat = Evaluateur.evaluer(secret, proposition);
            liste.add(new Essai(proposition, resultat));
        }

        // Test : relire la deuxième ligne -> RRRR / 2 / 0
        Essai deux = liste.get(1);
        System.out.println("Ligne 2 : " + deux.getProposition().getCode() + " / "
                + deux.getResultat().getBienPlaces() + " / "
                + deux.getResultat().getMalPlaces());
        System.out.println();

        // Test : afficher les dix lignes du plateau
        System.out.println("Essai   Proposition   BP   MP");
        for (int i = 0; i < 10; i++) {
            if (i < liste.size()) {
                afficherLigne(i + 1, liste.get(i));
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