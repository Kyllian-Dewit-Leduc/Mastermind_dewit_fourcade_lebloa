package mastermind.modele;

import java.util.Random;

/**
 * Tests des jalons du sujet.
 */
public class Verification {

    public static void main(String[] args) {
        jalon1();
        jalon2();
        jalon4();
    }

    static void jalon1() {
        System.out.println("=== Jalon 1 ===");

        
        System.out.println(Combinaison.COULEURS.charAt(0) + ", "
                + Combinaison.COULEURS.charAt(5) + ", "
                + Combinaison.COULEURS.indexOf("B") + ", "
                + Combinaison.COULEURS.indexOf("M") + ", "
                + Combinaison.COULEURS.indexOf("X"));

       
        System.out.println(Combinaison.estValide("r b r v") + ", "
                + Combinaison.estValide("RRRR") + ", "
                + Combinaison.estValide("RBR") + ", "
                + Combinaison.estValide("RBRVX") + ", "
                + Combinaison.estValide("R?RV") + ", "
                + Combinaison.estValide(""));

        
        Combinaison c = new Combinaison(Combinaison.normaliser("r b r v"));
        System.out.println(c.couleurA(0) + " " + c.couleurA(1) + " "
                + c.couleurA(2) + " " + c.couleurA(3));

        
        Combinaison t1 = Combinaison.tirer(new Random(12));
        Combinaison t2 = Combinaison.tirer(new Random(12));
        System.out.println(t1.getCode().equals(t2.getCode()) + " / "
                + Combinaison.estValide(t1.getCode()));
    }

    
    static String eval(String secret, String proposition) {
        Resultat r = Evaluateur.evaluer(new Combinaison(secret), new Combinaison(proposition));
        return "(" + r.getBienPlaces() + "," + r.getMalPlaces() + ")";
    }

    static void jalon2() {
        System.out.println("=== Jalon 2 ===");

        
        System.out.println("RBVJ / BBOO : " + eval("RBVJ", "BBOO")
                + "   RBVJ / OBOO : " + eval("RBVJ", "OBOO"));

        
        System.out.println("RBRV / BRVR : " + eval("RBRV", "BRVR"));

        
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

        
        System.out.println(eval("RBRV", "BRRR") + ", " + eval("RBRV", "JJOO")
                + ", " + eval("RBRV", "BRRR"));

       
    }
    
    
    static String ligne(Essai e) {
        return e.getProposition().getCode() + " / "
                + e.getResultat().getBienPlaces() + " / "
                + e.getResultat().getMalPlaces();
    }

    static void jalon4() {
        System.out.println("=== Jalon 4 ===");

       
        Partie p = new Partie(new Combinaison("RBRV"));
        System.out.println("Secret public : " + p.getSecretRevele());
        boolean r1 = p.proposer("XYZ");
        System.out.println("XYZ : " + r1 + " / " + p.getNombreEssais());
        boolean r2 = p.proposer("b r r r");
        System.out.println("b r r r : " + r2 + " / " + p.getNombreEssais()
                + "   ligne 1 : " + ligne(p.getEssai(0)));

      
        p = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 9; i++) {
            p.proposer("JJOO");
        }
        p.proposer("RBRV");
        System.out.println(p.getEtat() + " / " + p.getNombreEssais() + " / "
                + p.getSecretRevele() + "   ligne 10 : " + ligne(p.getEssai(9)));
        boolean r3 = p.proposer("JJOO");
        System.out.println("Essai en plus : " + r3 + " / " + p.getNombreEssais());

        
        p = new Partie(new Combinaison("RBRV"));
        for (int i = 0; i < 10; i++) {
            p.proposer("JJOO");
        }
        System.out.println(p.getEtat() + " / " + p.getNombreEssais() + " / "
                + p.getSecretRevele());
        System.out.println("ligne 1 : " + ligne(p.getEssai(0))
                + "   ligne 10 : " + ligne(p.getEssai(9)));
    }
}
