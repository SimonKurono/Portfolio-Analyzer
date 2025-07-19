package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test; 
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.json.JSONObject;



public class StockJsonTest {

    private Stock original;
    private PriceBar priceBar1;
    private PriceBar priceBar2;
    private PriceBar priceBar3;

    @BeforeEach
    public void runBefore() {
        original = new Stock("AAPL");
        priceBar1 = new PriceBar(LocalDate.of(2024,1,2), 10, 20, 0, 12);
        priceBar2 = new PriceBar(LocalDate.of(2024,1,3), 12, 22, 2, 14);
        priceBar3 = new PriceBar(LocalDate.of(2024,1,4), 14, 23, 1, 16);

    }

    @Test
    public void testRoundTripNone() {

        JSONObject obj = original.toJson();
        Stock copy = Stock.fromJson(obj);

        assertEquals(original.getTicker(), copy.getTicker());
        assertEquals(original.getPriceHistory().size(), copy.getPriceHistory().size());

    }

    @Test
    public void testRoundTripSingle() {
        original.addPriceBar(priceBar1);


        JSONObject obj = original.toJson();
        Stock copy = Stock.fromJson(obj);

        assertEquals(original.getTicker(), copy.getTicker());
        assertEquals(original.getPriceHistory().size(), copy.getPriceHistory().size());

    }

    @Test
    public void testRoundTripMultiple() {
        original.addPriceBar(priceBar1);
        original.addPriceBar(priceBar2);
        original.addPriceBar(priceBar3);

        JSONObject obj = original.toJson();
        Stock copy = Stock.fromJson(obj);

        assertEquals(original.getTicker(), copy.getTicker());
        assertEquals(original.getPriceHistory().size(), copy.getPriceHistory().size());

    }
}
