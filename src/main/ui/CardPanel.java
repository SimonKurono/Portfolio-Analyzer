package ui;

import javax.swing.JPanel;
import javax.swing.BorderFactory;
import java.awt.Color;
import java.awt.BorderLayout;

/** 
 * A plain white panel with a thin gray border. 
*/
public class CardPanel extends JPanel {

    /**
     * EFFECTS: Constructs a simple card panel with a 
     *          thin gray border
     */
    public CardPanel(String title) {
        super(new BorderLayout());
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        add(new javax.swing.JLabel(title, javax.swing.JLabel.CENTER), BorderLayout.CENTER);
    }
}
