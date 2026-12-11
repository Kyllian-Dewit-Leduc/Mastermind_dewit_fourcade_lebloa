/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.ihm;
import java.awt.GridLayout;
import javax.swing.*;
import mastermind.modele.Combinaison;
import mastermind.modele.Partie;


/**
 *
 * @author leblo
 */
public class TestGraphique {

    public static void main(String[] args) {
        
        PionGraphique pion = new PionGraphique();
        pion.afficher("J");
        JOptionPane.showMessageDialog(null, pion, "Pion J", JOptionPane.PLAIN_MESSAGE);
        pion.afficher("");
        JOptionPane.showMessageDialog(null, pion, "Pion vide", JOptionPane.PLAIN_MESSAGE);

        
        Partie partie = new Partie(new Combinaison("RBRV"));
        partie.proposer("JJOO");
        LigneGraphique ligne1 = new LigneGraphique(1);
        LigneGraphique ligne2 = new LigneGraphique(2);
        ligne1.afficher(partie.getEssai(0));
        ligne2.afficher(null);
        JPanel panneau = new JPanel(new GridLayout(2, 1, 0, 3));
        panneau.add(ligne1);
        panneau.add(ligne2);
        JOptionPane.showMessageDialog(null, panneau, "Deux lignes", JOptionPane.PLAIN_MESSAGE);
    }
}
