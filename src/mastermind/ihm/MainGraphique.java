package mastermind.ihm;

/**
 * Lance la fenêtre du Mastermind.
 * Argument -demo : secret fixe RBRV.
 */
public class MainGraphique {

    public static void main(String[] args) {
        boolean demo = args.length > 0 && args[0].equals("-demo");
        javax.swing.SwingUtilities.invokeLater(
                () -> new FenetreJeu(demo).setVisible(true));
    }
}
