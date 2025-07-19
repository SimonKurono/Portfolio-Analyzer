package model;

import org.json.JSONObject;
import org.json.JSONArray;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PortfolioJsonTest {

    private Portfolio original;
    private Stock aapl;
    private PriceBar pb1;
    private PriceBar pb2;

    @BeforeEach
    void setup() {
        original = new Portfolio();
        aapl = new Stock("AAPL");
        pb1 = new PriceBar(LocalDate.of(2024, 1, 2), 10, 15, 5, 12);
        pb2 = new PriceBar(LocalDate.of(2024, 1, 3), 12, 18, 7, 14);
    }

    @Test
    void testJsonStructureEmpty() {
        JSONObject obj = original.toJson();
        assertTrue(obj.has("portfolio"), "JSON should have 'portfolio' key");
        JSONArray arr = obj.getJSONArray("portfolio");
        assertEquals(0, arr.length(), "Empty portfolio should serialize to empty array");
    }

    @Test
    void testEmptyRoundTrip() {
        JSONObject obj = original.toJson();
        Portfolio copy = Portfolio.fromJson(obj);
        assertTrue(copy.getPortfolioList().isEmpty(), "Round‑trip of empty portfolio yields empty");
    }

    @Test
    void testSingleStockRoundTrip() {
        original.addStock(aapl);
        JSONObject obj = original.toJson();
        Portfolio copy = Portfolio.fromJson(obj);

        // size and ticker
        assertEquals(1,    copy.getPortfolioList().size());
        Stock loaded = copy.getStockByTicker("AAPL");
        assertNotNull(loaded);
        assertEquals("AAPL", loaded.getTicker());
        assertTrue(loaded.getPriceHistory().isEmpty(), "New stock should have no price history");
    }

    @Test
    void testMultipleStocksRoundTripAndOrder() {
        Stock tsla = new Stock("TSLA");
        Stock amzn = new Stock("AMZN");

        original.addStock(aapl);
        original.addStock(tsla);
        original.addStock(amzn);

        JSONObject obj = original.toJson();
        Portfolio copy = Portfolio.fromJson(obj);

        List<Stock> list = copy.getPortfolioList();
        assertEquals(3, list.size());
        assertEquals("AAPL", list.get(0).getTicker());
        assertEquals("TSLA", list.get(1).getTicker());
        assertEquals("AMZN", list.get(2).getTicker());
    }

    @Test
    void testPriceHistoryRoundTrip() {
        aapl.addPriceBar(pb1);
        aapl.addPriceBar(pb2);
        original.addStock(aapl);

        JSONObject obj = original.toJson();
        Portfolio copy = Portfolio.fromJson(obj);

        Stock loaded = copy.getStockByTicker("AAPL");
        assertNotNull(loaded);
        List<PriceBar> history = loaded.getPriceHistory();
        assertEquals(2, history.size());
        assertEquals(pb1.getClose(), history.get(0).getClose(), 0.0001);
        assertEquals(pb2.getDate(), history.get(1).getDate());
    }

    @Test
    void testGetPortfolioListUnmodifiable() {
        original.addStock(aapl);
        Portfolio copy = Portfolio.fromJson(original.toJson());
        List<Stock> list = copy.getPortfolioList();
        assertThrows(UnsupportedOperationException.class,
                     () -> list.add(new Stock("META")),
                     "getPortfolioList should return unmodifiable list");
    }
}
