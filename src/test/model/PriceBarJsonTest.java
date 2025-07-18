package model;

import org.json.JSONObject;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class PriceBarJsonTest {
    @Test
    public void testRoundTrip() {
        PriceBar original = new PriceBar(LocalDate.of(2024,01,02),10,15,5,12);

        JSONObject jObj = original.toJson();
        PriceBar copy = PriceBar.fromJson(jObj);

        assertEquals(original.getDate(),copy.getDate());
        assertEquals(original.getOpen(), copy.getOpen());
        assertEquals(original.getHigh(), copy.getHigh());
        assertEquals(original.getLow(), copy.getLow());
        assertEquals(original.getClose(), copy.getClose());
    }

}
