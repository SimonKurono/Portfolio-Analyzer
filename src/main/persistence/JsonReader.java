package persistence;

import model.Portfolio;
import org.json.JSONObject;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;


/*
 * Reads a portfolio from a JSON file
 */
public class JsonReader {
    private final String source;

    /**
     * REQUIRES: source is a valid file path relative to root
     * EFFECTS : constructs a reader for a file
     */
    public JsonReader(String source) {
        this.source = source;
    }

    /**
     * REQUIRES: the file at source exists and contains a JSON object
     *           in format produced by Portfolio.toJSON()
     * EFFECTS : parses the file and returns corresponding portfolio,
     *           throws IOExecption if error occurs
     */
    public Portfolio read() throws IOException {
        String jsonData = Files.readString(Paths.get(source));
        JSONObject obj = new JSONObject(jsonData);

        return Portfolio.fromJson(obj);
    }
}
