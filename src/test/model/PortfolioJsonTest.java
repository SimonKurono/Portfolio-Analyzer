package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.json.JSONObject;

public class PortfolioJsonTest {
    
    private Portfolio originalPortfolio;
    private Stock aapl, tsla, amzn;
    
    @BeforeEach
    public void runBefore() {
        originalPortfolio = new Portfolio();
        aapl = new Stock("AAPL");
        tsla = new Stock("TSLA");
        amzn = new Stock("AMZN");
    }

    @Test
    public void testRoundTripNone() {
        JSONObject jObj = originalPortfolio.toJson();
        Portfolio copyPortfolio = Portfolio.fromJson(jObj);

        assertEquals(originalPortfolio.getPortfolioList().size(),copyPortfolio.getPortfolioList().size());
        assertNull(originalPortfolio.getStockByTicker("AAPL"));
        assertNull(originalPortfolio.getStockByTicker("AAPL"));
    }

    public void testRoundTripSingle() {
        originalPortfolio.addStock(aapl);
        JSONObject jObj = originalPortfolio.toJson();
        Portfolio copyPortfolio = Portfolio.fromJson(jObj);

        assertEquals(originalPortfolio.getPortfolioList().size(),copyPortfolio.getPortfolioList().size());
    }

    public void testRoundTripMultiple() {
        originalPortfolio.addStock(aapl);
        originalPortfolio.addStock(tsla);
        originalPortfolio.addStock(amzn);

        JSONObject jObj = originalPortfolio.toJson();
        Portfolio copyPortfolio = Portfolio.fromJson(jObj);

        assertEquals(originalPortfolio.getPortfolioList().size(),copyPortfolio.getPortfolioList().size());
    }

}
