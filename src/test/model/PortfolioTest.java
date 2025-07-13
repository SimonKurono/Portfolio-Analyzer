package model;
import java.time.LocalDate;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.Before;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PortfolioTest {

    private Portfolio portfolio;
    private Stock apple;
    private Stock tesla;

    @BeforeEach
    public void runBefore(){
        portfolio = new Portfolio();
        apple = new Stock("AAPL");
        tesla = new Stock("TSLA");
    }

    @Test
    public void testConstructor(){
        assertEquals(0,portfolio.getPortfolioList().size());
    }

    @Test
    public void testAddStock(){
        assertEquals(0, portfolio.getPortfolioList().size());
        portfolio.addStock(apple);
        assertTrue(portfolio.getPortfolioList().contains(apple));
        portfolio.addStock(tesla);
        assertTrue(portfolio.getPortfolioList().contains(tesla));
    }

    @Test 
    public void testRemoveStock(){
        portfolio.addStock(apple);
        portfolio.addStock(tesla);
        portfolio.removeStock(apple);
        assertFalse(portfolio.getPortfolioList().contains(apple));
        portfolio.removeStock(tesla);
        assertFalse(portfolio.getPortfolioList().contains(tesla));
    }
}
