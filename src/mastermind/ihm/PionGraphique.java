/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.ihm;
import javax.swing.*;
import java.awt.*;

/**
 *
 * @author leblo
 */
public class PionGraphique extends JLabel {

    public PionGraphique() {
        super("", SwingConstants.CENTER);
        setOpaque(true);
        setPreferredSize(new Dimension(42, 30));
        setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        afficher("");
    }

    /** Couleur de fond associée à un code. */
    public static Color fond(String code) {
        switch (code) {
            case "R": return new Color(159, 55, 68);
            case "B": return new Color(40, 86, 139);
            case "V": return new Color(40, 113, 89);
            case "J": return new Color(255, 219, 114);
            case "O": return new Color(255, 192, 138);
            case "M": return new Color(114, 78, 135);
            default: return Color.WHITE;
        }
    }

    /** Couleur du texte : noir sur fond clair, blanc sur fond foncé. */
    public static Color encre(String code) {
        return code.isEmpty() || "J".equals(code) || "O".equals(code)
                ? Color.BLACK : Color.WHITE;
    }

    /** Affiche le pion du code donné, ou un point pour un emplacement libre. */
    public void afficher(String code) {
        setText(code.isEmpty() ? "." : code);
        setForeground(encre(code));
        setBackground(fond(code));
    }
}

