package persistence;

import model.Portfolio;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

/**
 * Writes a Portfolio as a JSON test to a file
 */
public class JsonWriter {
    private final String destination;
    private PrintWriter writer;
    private static final int TABS = 4;

    /**
     * REQUIRES: destination is a valid filesystem path
     * MODIFIES: this
     * EFFECTS : constructs a writer that will save to the given path
     */
    public JsonWriter(String destination) {
        this.destination = destination;
    }

    /**
     * REQUIRES: destination exists or can be created
     * MODIFIES: this
     * EFFECTS : opens file for writing, throwing if unable to create it
     */
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(destination);
    }

    /**
     * REQUIRES: open()
     * MODIFIES: this, the file at destination
     * EFFECTS : writes the JSON representation of portfolio
     */
    public void write(Portfolio portfolio) {
        writer.print(portfolio.toJson().toString(TABS));
    }

    /**
     * REQUIRES: open() has been called, writer is not null
     * MODIFIES: this, file at destination
     * EFFECTS : closes the writer
     */
    public void close() {
        if (writer != null) {
            writer.close();
        }
    }
}
