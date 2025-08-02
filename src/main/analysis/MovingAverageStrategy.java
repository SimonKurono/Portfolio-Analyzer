package analysis;

import model.Stock;
import model.PriceBar;

import java.util.List;

/**
 * Simple moving‑average crossover strategy with dead‑zone threshold.
 */
public class MovingAverageStrategy implements AnalysisStrategy {
    private final int shortWindow;
    private final int longWindow;
    private final double threshold;

    /**
     * REQUIRES: 0 < shortWindow < longWindow, threshold >= 0
     */
    public MovingAverageStrategy(int shortWindow, int longWindow, double threshold) {
        this.shortWindow = shortWindow;
        this.longWindow = longWindow;
        this.threshold = threshold;
    }


    /**
     * REQUIRES: stock is not null
     * EFFECTS : Sends back a recommendation to buy or sell a stock
     *           based on short and long term moving averages
     */
    @Override
    public Recommendation analyze(Stock stock) {
        List<PriceBar> history = stock.getPriceHistory();
        int length = history.size();

        List<PriceBar> longW = history.subList(length - longWindow, length);
        List<PriceBar> shortW = history.subList(length - shortWindow, length);

        double longAvg = stock.getAvgClose(longW);
        double shortAvg = stock.getAvgClose(shortW);
        double diff = shortAvg - longAvg;

        if (diff > threshold) {
            return Recommendation.BUY;
        } else if (diff < -threshold) {
            return Recommendation.SELL;
        } else {
            return Recommendation.HOLD;
        }
    }
}
