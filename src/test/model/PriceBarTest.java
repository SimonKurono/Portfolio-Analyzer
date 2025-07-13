package model;

import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PriceBarTest {
    private PriceBar bar;

    @BeforeEach
    public void runBefore() {
        bar = new PriceBar(LocalDate.of(2024,1,2), 10, 15, 5, 10);
    }

    @Test
    public void testConstructor() {
        assertEquals(2024,bar.getDate().getYear());
        assertEquals(1,bar.getDate().getMonthValue());
        assertEquals(2,bar.getDate().getDayOfMonth());
        assertEquals(10, bar.getOpen());
        assertEquals(15, bar.getHigh());
        assertEquals(5, bar.getLow());
        assertEquals(10, bar.getClose());
    }
}
