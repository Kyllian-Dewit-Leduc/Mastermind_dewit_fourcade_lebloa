package mastermind.modele;

import java.util.Random;

/**
 * Tests des jalons du sujet. Lancer avec clic droit > Run File.
 */
public class Verification {

    public static void main(String[] args) {
        jalon1();
    }

    static void jalon1() {
        System.out.println("=== Jalon 1 ===");

        // Repérer les couleurs autorisées -> R, M, 1, 5, -1
        System.out.println(Combinaison.COULEURS.charAt(0) + ", "
                + Combinaison.COULEURS.charAt(5) + ", "
                + Combinaison.COULEURS.indexOf("B") + ", "
                + Combinaison.COULEURS.indexOf("M") + ", "
                + Combinaison.COULEURS.indexOf("X"));

        // Accepter ou refuser -> true, true, false, false, false, false
        System.out.println(Combinaison.estValide("r b r v") + ", "
                + Combinaison.estValide("RRRR") + ", "
                + Combinaison.estValide("RBR") + ", "
                + Combinaison.estValide("RBRVX") + ", "
                + Combinaison.estValide("R?RV") + ", "
                + Combinaison.estValide(""));

        // Lire les positions -> R B R V
        Combinaison c = new Combinaison(Combinaison.normaliser("r b r v"));
        System.out.println(c.couleurA(0) + " " + c.couleurA(1) + " "
                + c.couleurA(2) + " " + c.couleurA(3));

        // Reproduire un tirage -> true / true
        Combinaison t1 = Combinaison.tirer(new Random(12));
        Combinaison t2 = Combinaison.tirer(new Random(12));
        System.out.println(t1.getCode().equals(t2.getCode()) + " / "
                + Combinaison.estValide(t1.getCode()));
    }
}
