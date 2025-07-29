package ui;

import javax.swing.*;
import javax.swing.plaf.FontUIResource;
import java.awt.*;
import java.io.InputStream;

public class LookAndFeelUtil {
    public static void installNimbusWithRoboto() {
        try {                          // Nimbus
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels())
                if ("Nimbus".equals(info.getName())) UIManager.setLookAndFeel(info.getClassName());
            UIManager.put("control", Color.WHITE);
            loadRoboto();
        } catch (Exception ignored) {}
    }
    private static void loadRoboto() {
        try (InputStream is = LookAndFeelUtil.class.getResourceAsStream("/fonts/Roboto-Regular.ttf")) {
            if (is == null) return;
            Font roboto = Font.createFont(Font.TRUETYPE_FONT, is).deriveFont(14f);
            FontUIResource fui = new FontUIResource(roboto);
            UIManager.getLookAndFeelDefaults().keySet().forEach(k -> {
                if (UIManager.get(k) instanceof FontUIResource) UIManager.put(k, fui);
            });
        } catch (Exception ignored) {}
    }
}
