package mastermind.modele;

import java.util.Random;

/**
 * Tests des jalons du sujet. Lancer avec clic droit > Run File.
 */
public class Verification {

    public static void main(String[] args) {
        jalon1();
        jalon2();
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

    /** Évalue deux codes et renvoie le couple "(BP,MP)". */
    static String eval(String secret, String proposition) {
        Resultat r = Evaluateur.evaluer(new Combinaison(secret), new Combinaison(proposition));
        return "(" + r.getBienPlaces() + "," + r.getMalPlaces() + ")";
    }

    static void jalon2() {
        System.out.println("=== Jalon 2 ===");

        // Un seul bleu disponible -> (1,0) et (1,0)
        System.out.println("RBVJ / BBOO : " + eval("RBVJ", "BBOO")
                + "   RBVJ / OBOO : " + eval("RBVJ", "OBOO"));

        // Tous présents, tous déplacés -> (0,4)
        System.out.println("RBRV / BRVR : " + eval("RBRV", "BRVR"));

        // Série de régression du sujet
        String[][] cas = {
            {"RBRV", "RBRV", "4", "0"},
            {"RBRV", "JJOO", "0", "0"},
            {"RBRV", "RRRR", "2", "0"},
            {"RBRV", "BRRR", "1", "2"},
            {"RBRV", "BRVR", "0", "4"},
            {"RBVJ", "BBOO", "1", "0"},
            {"RRBB", "BBRR", "0", "4"},
            {"RRRR", "RBBB", "1", "0"},
            {"RBVJ", "RBVM", "3", "0"}
        };
        for (int i = 0; i < cas.length; i++) {
            Resultat r = Evaluateur.evaluer(new Combinaison(cas[i][0]), new Combinaison(cas[i][1]));
            boolean ok = r.getBienPlaces() == Integer.parseInt(cas[i][2])
                    && r.getMalPlaces() == Integer.parseInt(cas[i][3]);
            System.out.println(cas[i][0] + " " + cas[i][1] + " -> "
                    + r.getBienPlaces() + " BP / " + r.getMalPlaces() + " MP   "
                    + (ok ? "OK" : "ERREUR"));
        }

        // Enchaîner les appels -> (1,2), (0,0), (1,2)
        System.out.println(eval("RBRV", "BRRR") + ", " + eval("RBRV", "JJOO")
                + ", " + eval("RBRV", "BRRR"));

        // Une réponse impossible : 3 BP et 1 MP ne peut jamais sortir.
        // Après trois positions exactes, il ne reste qu'une position :
        // si les deux couleurs sont égales on a 4 BP, sinon 3 BP et 0 MP.
    }
}
