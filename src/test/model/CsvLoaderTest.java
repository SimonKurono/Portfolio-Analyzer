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
        assertFalse(aapl.getPriceHistory().isEmpty());  
        assertEquals(211.16, aapl.getPriceHistory().get(0).getClose(), 211.16);
    }

    @Test
    public void testLoadFromFolder() throws IOException {
        Stock testStock = CsvLoader.load(Paths.get("data","tsla.csv"), "TSLA");
        assertFalse(testStock.getPriceHistory().isEmpty());
    }

    @Test
    void testLoadFromDataFolderWorks() throws IOException {
        String ticker = "AAPL";

        Stock stock = CsvLoader.loadFromDataFolder(ticker);

        assertNotNull(stock);
        assertEquals(ticker, stock.getTicker());

        assertFalse(stock.getPriceHistory().isEmpty());

        PriceBar first = stock.getPriceHistory().get(0);
        PriceBar last  = stock.getPriceHistory().get(stock.getPriceHistory().size() - 1);
        assertNotNull(first.getDate());
        assertNotNull(last.getDate());
    }
}