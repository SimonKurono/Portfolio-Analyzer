package analysis;

import model.Stock;
import model.PriceBar;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class MovingAverageStrategyTest {
    private Stock stock;

    @BeforeEach
    public void runBefore() {
        stock = new Stock("T");
    }

    @Test
    public void testBuyWhenShortAvgExceedsLongByThreshold() {  
        // prices: 1, 2, 3
        stock.addPriceBar(new PriceBar(LocalDate.of(2024,1,1),1,1,1,1));
        stock.addPriceBar(new PriceBar(LocalDate.of(2024,1,2),2,2,2,2));
        stock.addPriceBar(new PriceBar(LocalDate.of(2024,1,3),3,3,3,3));

        // short=2 avg=(2+3)/2=2.5; long=3 avg=(1+2+3)/3=2; diff=0.5
        // threshold=0.1 → BUY
        MovingAverageStrategy strat = new MovingAverageStrategy(2, 3, 0.1);
        assertEquals(Recommendation.BUY, strat.analyze(stock));
    }

    @Test
    public void testSellWhenShortAvgBelowLongByThreshold() {
        // prices: 5, 4, 3
        stock.addPriceBar(new PriceBar(LocalDate.of(2024,1,1),5,5,5,5));
        stock.addPriceBar(new PriceBar(LocalDate.of(2024,1,2),4,4,4,4));
        stock.addPriceBar(new PriceBar(LocalDate.of(2024,1,3),3,3,3,3));

        // short=2 avg=(4+3)/2=3.5; long=3 avg=(5+4+3)/3=4; diff=-0.5
        // threshold=0.1 → SELL
        MovingAverageStrategy strat = new MovingAverageStrategy(2, 3, 0.1);
        assertEquals(Recommendation.SELL, strat.analyze(stock));
    }

    @Test
    public void testHoldWhenDiffWithinThreshold() {
        // prices: 1, 2, 2
        stock.addPriceBar(new PriceBar(LocalDate.of(2024,1,1),1,1,1,1));
        stock.addPriceBar(new PriceBar(LocalDate.of(2024,1,2),2,2,2,2));
        stock.addPriceBar(new PriceBar(LocalDate.of(2024,1,3),2,2,2,2));

        // short=2 avg=(2+2)/2=2; long=3 avg=(1+2+2)/3≈1.666; diff≈0.333
        // threshold=0.5 → HOLD
        MovingAverageStrategy strat = new MovingAverageStrategy(2, 3, 0.5);
        assertEquals(Recommendation.HOLD, strat.analyze(stock));
    }
}
