package model;

import java.time.LocalDate;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StockTest {
    private Stock stock;
    private PriceBar priceBar1;
    private PriceBar priceBar2;
    private PriceBar priceBar3;
    
    
    @BeforeEach
    public void runBefore() {
        stock = new Stock("AAPL");
        priceBar1 = new PriceBar(LocalDate.of(2024,1,2), 10, 20, 0, 12);
        priceBar2 = new PriceBar(LocalDate.of(2024,1,3), 12, 22, 2, 14);
        priceBar3 = new PriceBar(LocalDate.of(2024,1,4), 14, 23, 1, 16);
        
    }

    @Test
    public void testConstructor() {
        assertEquals("AAPL",stock.getTicker());
        assertTrue(stock.getPriceHistory().isEmpty());
    }

    @Test
    public void testAddPriceBar() {
        stock.addPriceBar(priceBar1);
        assertTrue(stock.getPriceHistory().contains(priceBar1));
        stock.addPriceBar(priceBar2);
        assertTrue(stock.getPriceHistory().contains(priceBar2));
    }

    @Test
    public void testGetMaxClose() {
        stock.addPriceBar(priceBar1);
        stock.addPriceBar(priceBar2);
        stock.addPriceBar(priceBar3);

        assertEquals(16, stock.getMaxClose(stock.getPriceHistory()));
    }

    @Test
    public void testGetMinClose() {
        stock.addPriceBar(priceBar1);
        stock.addPriceBar(priceBar2);
        stock.addPriceBar(priceBar3);

        assertEquals(12, stock.getMinClose(stock.getPriceHistory()));
    }

    @Test
    public void testGetAvgClose() {
        stock.addPriceBar(priceBar1);
        stock.addPriceBar(priceBar2);
        stock.addPriceBar(priceBar3);

        assertEquals(14, stock.getAvgClose(stock.getPriceHistory()));
    }

    @Test
    public void testWindow() {
        stock.addPriceBar(priceBar1);
        stock.addPriceBar(priceBar2);
        stock.addPriceBar(priceBar3);

        ArrayList<PriceBar> testArray = new ArrayList<>();
        testArray.add(priceBar2);
        testArray.add(priceBar3);
        assertEquals(testArray, stock.window(LocalDate.of(2024,1,3),LocalDate.of(2024,1,4)));
    }
    

}
