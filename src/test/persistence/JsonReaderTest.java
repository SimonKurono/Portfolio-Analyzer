package persistence;

import model.Portfolio;
import model.Stock;
import model.PriceBar;
import persistence.JsonReaderTest;

import org.json.JSONWriter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;

public class JsonReaderTest {

    private Portfolio originalPortfolio;
    private Stock apple;
    private PriceBar priceBar;
    private String destination;

    @BeforeEach
    public void runBefore() {
        originalPortfolio = new Portfolio();
        apple = new Stock("AAPL");
        priceBar = new PriceBar(LocalDate.of(2024, 1, 2), 10, 15, 5, 12);
        destination = "data/testReader.json";
    }

    @Test
    public void testRoundTrip() throws IOException{
        apple.addPriceBar(priceBar);
        originalPortfolio.addStock(apple);

        JsonWriter writer = new JsonWriter(destination);
        writer.open();
        writer.write(originalPortfolio);
        writer.close();

        JsonReader reader = new JsonReader(destination);
        Portfolio readPortfolio = reader.read();

        assertTrue(readPortfolio.contains("AAPL"));
        assertEquals(1, readPortfolio.getPortfolioList().size());
    }
}
