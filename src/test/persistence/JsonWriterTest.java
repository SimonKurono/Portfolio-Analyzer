package persistence;

import model.Portfolio;
import model.Stock;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for JsonWriter in the persistence package.
 */
public class JsonWriterTest {

    @Test
    void testOpenWriteCloseCreatesFile() throws IOException {
        String dest = "data/testPortfolio.json";
        JsonWriter writer = new JsonWriter(dest);

        
        writer.open();
        writer.write(new Portfolio());
        writer.close();

        Path path = Path.of(dest);
        assertTrue(Files.exists(path), "File should exist after write");

        String json = Files.readString(path);
        assertTrue(json.contains("\"portfolio\""));
    }

    @Test
    void testWriteNonEmptyPortfolio() throws IOException {
        String dest = "data/testPortfolio2.json";
        Portfolio portfolio = new Portfolio();

        portfolio.addStock(new Stock("AAPL"));

        JsonWriter writer = new JsonWriter(dest);
        writer.open();
        writer.write(portfolio);
        writer.close();

        String json = Files.readString(Path.of(dest));

        assertTrue(json.contains("\"AAPL\""));
    }

}
