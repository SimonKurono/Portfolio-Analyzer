package ui;

import javax.swing.*;
import java.awt.*;

/**
 * Central styling helpers – accent colour & button tint.
 */
public final class UiStyle {

    private UiStyle() {
    } 
    
    public static final Color ACCENT = new Color(0x6A0DAD);

    /**
     * REQUIRES: none
     * MODIFIES: UIManager defaults
     * EFFECTS : sets Nimbus purple accent & focus colours once.
     */
    public static void installNimbusAccent() {
        UIManager.put("nimbusSelection", ACCENT);
        UIManager.put("nimbusFocus", ACCENT.darker());
        UIManager.put("Button.background", Color.WHITE);
        UIManager.put("Button.foreground", ACCENT.darker());
    }

    /**
     * REQUIRES: btn ≠ null
     * MODIFIES: btn
     * EFFECTS : minimal flat-look button in accent colour.
     */
    public static void styleFlatButton(AbstractButton btn) {
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setBackground(Color.WHITE);
        btn.setForeground(ACCENT.darker());
    }
}
