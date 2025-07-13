package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.nio.file.Paths;
import static org.junit.jupiter.api.Assertions.*;

class CsvLoaderTest {
    private Stock aapl;

    @BeforeEach
    public void runBefore() throws Exception {
         aapl = CsvLoader.load(Paths.get("data", "aapl.csv"), "AAPL");
    }

    @Test
    void loadSampleAapl() {
        assertEquals("AAPL", aapl.getTicker());
        assertEquals(11236, aapl.getPriceHistory().size());  
        assertEquals(211.16, aapl.getPriceHistory().get(0).getClose(), 0.001);
    }
}