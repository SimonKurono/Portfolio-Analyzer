package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Paths;
import static org.junit.jupiter.api.Assertions.*;

class CsvLoaderTest {
    private Stock aapl;

    @BeforeEach
    public void runBefore() throws Exception {
        aapl = CsvLoader.load(Paths.get("data", "aapl.csv"), "AAPL");
    }

    @Test
    public void loadSampleAapl() {
        assertEquals("AAPL", aapl.getTicker());
        assertTrue(aapl.getPriceHistory().size() >= 1000);  
        assertEquals(211.16, aapl.getPriceHistory().get(0).getClose(), 0.001);
    }

    @Test
    public void testLoadFromFolder() throws IOException {
        Stock testStock = CsvLoader.load(Paths.get("data","tsla.csv"), "TSLA");
        assertFalse(testStock.getPriceHistory().isEmpty());
    }
}