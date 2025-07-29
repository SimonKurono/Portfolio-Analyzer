package ui;

import javax.swing.*;
import java.awt.*;

public class FooterCard extends Card {
    private final JLabel status = new JLabel("Ready");
    
    public FooterCard() {
        JButton save = new JButton("Save"); JButton load = new JButton("Load");
        add(status, BorderLayout.EAST);
        JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT,6,0)); btns.setOpaque(false);
        btns.add(save); btns.add(load); add(btns, BorderLayout.WEST);
    }

    public void setStatus(String s) { 
        status.setText(s); 
    }
}