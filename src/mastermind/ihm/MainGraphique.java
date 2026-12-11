package mastermind.ihm;


public class MainGraphique {

    public static void main(String[] args) {
        boolean demo = args.length > 0 && args[0].equals("-demo");
        javax.swing.SwingUtilities.invokeLater(
                () -> new FenetreJeu(demo).setVisible(true));
    }
}
