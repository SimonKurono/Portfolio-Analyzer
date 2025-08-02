package ui;

import model.Portfolio;

import org.json.JSONObject;

import javax.swing.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Tiny helper that persists a Portfolio to / from JSON
 */
public final class PortfolioIO {

    private PortfolioIO() {
    }

    /**
     * REQUIRES: portfolio != null
     * MODIFIES: file system at path
     * EFFECTS : writes the portfolio as pretty-printed JSON to path
     *           Shows a Swing error dialog if an IOException occurs.
     */
    public static void save(Portfolio portfolio, Path path, JFrame parent) {
        try {
            JSONObject obj = portfolio.toJson();
            Files.writeString(path, obj.toString(2)); 
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(parent,
                    "Could not save file:\n" + ex.getMessage(),
                    "Save Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * REQUIRES: file at path contains valid portfolio JSON
     * MODIFIES: none
     * EFFECTS : returns a new Portfolio built from the file contents.
     *           If loading fails, shows an error dialog and returns null.
     */
    public static Portfolio load(Path path, JPanel parent) {
        try {
            String txt = Files.readString(path);
            JSONObject obj = new JSONObject(txt);
            return Portfolio.fromJson(obj);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(parent,
                    "Could not load file:\n" + ex.getMessage(),
                    "Load Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
}
