package mastermind.modele;

/**
 * Calcule le résultat d'une proposition par rapport au secret.
 * Aucun état n'est conservé entre deux appels.
 */
public class Evaluateur {

    public static Resultat evaluer(Combinaison secret, Combinaison proposition) {
        int bienPlaces = 0;
        int malPlaces = 0;
        // Une case par couleur, dans l'ordre de COULEURS (R, B, V, J, O, M)
        int[] resteSecret = new int[6];
        int[] resteProposition = new int[6];

        // Premier passage : comparer les positions une par une
        for (int i = 0; i < 4; i++) {
            String s = secret.couleurA(i);
            String p = proposition.couleurA(i);
            if (s.equals(p)) {
                bienPlaces++;
            } else {
                resteSecret[Combinaison.COULEURS.indexOf(s)]++;
                resteProposition[Combinaison.COULEURS.indexOf(p)]++;
            }
        }

        // Second passage : pour chaque couleur, on peut former au plus
        // min(reste du secret, reste de la proposition) paires
        for (int c = 0; c < 6; c++) {
            malPlaces = malPlaces + Math.min(resteSecret[c], resteProposition[c]);
        }

        return new Resultat(bienPlaces, malPlaces);
    }
}
