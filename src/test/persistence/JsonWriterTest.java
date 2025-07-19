package persistence;

import model.Portfolio;
import model.Stock;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for JsonWriter in the persistence package.
 */
public class JsonWriterTest {

    private JsonWriter writer;
    private final String destination = "data/testPortfolio.json";

    @BeforeEach
    public void runBefore() {
        writer = new JsonWriter(destination);
    }

    @Test
    public void testOpenWriteCloseCreatesFile() throws IOException {
        JsonWriter writer = new JsonWriter(destination);

        writer.open();
        writer.write(new Portfolio());
        writer.close();

        Path path = Path.of(destination);
        assertTrue(Files.exists(path), "File should exist after write");

        String json = Files.readString(path);
        assertTrue(json.contains("\"portfolio\""));
    }


    @Test
    public void testWriteNonEmptyPortfolio() throws IOException {
        Portfolio portfolio = new Portfolio();
        portfolio.addStock(new Stock("AAPL"));

        writer.open();
        writer.write(portfolio);
        writer.close();

        String json = Files.readString(Path.of(destination));

        assertTrue(json.contains("\"AAPL\""));
    }

}
