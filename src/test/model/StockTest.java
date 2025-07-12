package model;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StockTest {
    private Stock stock;
    
    
    @BeforeEach
    public void runBefore() {
        stock = new Stock("AAPL");
        
    }

    @Test
    public void testConstructor() {
        assertEquals("AAPL",stock.getTicker());
        assertEquals(0,stock.getHistory().size());
    }

    @Test
    public void testAddPriceBar() {
        //stub (will implement after PriceBar implemented)
    }

    @Test
    public void testGetMaxClose() {
        //stub (will implement after PriceBar implemented)
    }

    @Test
    public void testGetMinClose() {
        //stub (will implement after PriceBar implemented)
    }

    @Test
    public void testGetAvgClose() {
        //stub (will implement after PriceBar implemented)
    }

    @Test
    public void testWindow() {
        //stub (will implement after PriceBar implemented)
    }
    

}
