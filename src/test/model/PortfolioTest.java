package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PortfolioTest {

    private Portfolio portfolio;
    private Stock apple;
    private Stock tesla;

    @BeforeEach
    public void runBefore() {
        portfolio = new Portfolio();
        apple = new Stock("AAPL");
        tesla = new Stock("TSLA");
    }

    @Test
    public void testConstructor() {
        assertEquals(0,portfolio.getPortfolioList().size());
    }

    @Test
    public void testAddStock() {
        assertEquals(0, portfolio.getPortfolioList().size());
        portfolio.addStock(apple);
        assertTrue(portfolio.getPortfolioList().contains(apple));
        portfolio.addStock(tesla);
        assertTrue(portfolio.getPortfolioList().contains(tesla));
    }

    @Test 
    public void testRemoveStock() {
        portfolio.removeStock("AAPL");
        assertFalse(portfolio.contains("AAPL"));

        portfolio.addStock(apple);
        portfolio.addStock(tesla);
        portfolio.removeStock("AMZN");
        assertFalse(portfolio.contains("AMZN"));

        portfolio.removeStock("AAPL");
        assertFalse(portfolio.getPortfolioList().contains(apple));
        portfolio.removeStock("TSLA");
        assertFalse(portfolio.getPortfolioList().contains(tesla));

    }

    @Test
    public void testContains() {
        portfolio.addStock(apple);
        portfolio.addStock(tesla);

        assertTrue(portfolio.contains("AAPL"));
        portfolio.removeStock("AAPL");
        assertFalse(portfolio.contains("AAPL"));

        portfolio.removeStock("TSLA");
        assertFalse(portfolio.contains("TSLA"));
    }

    @Test 
    public void testGet() {
        portfolio.addStock(apple);
        portfolio.addStock(tesla);

        assertEquals(apple,portfolio.getStockByTicker("AAPL"));
        assertNull(portfolio.getStockByTicker("AMZN"));
    }

    @Test
    public void testClear() {
        assertTrue(portfolio.getPortfolioList().isEmpty());

        portfolio.addStock(apple);
        portfolio.clear();
        assertTrue(portfolio.getPortfolioList().isEmpty());

        portfolio.addStock(apple);
        portfolio.addStock(tesla);
        portfolio.clear();
        assertTrue(portfolio.getPortfolioList().isEmpty());
    }
}
