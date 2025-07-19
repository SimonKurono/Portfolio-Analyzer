package analysis;

import model.Stock;

/**
 * Simple moving‑average crossover strategy with dead‑zone threshold.
 */
public class MovingAverageStrategy implements AnalysisStrategy{
    private final int shortWindow;
    private final int longWindow;
    private final double threshold;

    public MovingAverageStrategy(int shortWindow, int longWindow, double threshold) {
        this.shortWindow = shortWindow;
        this.longWindow = longWindow;
        this.threshold = threshold;
    }

    @Override
    public Recommendation analyze(Stock stock) {
        return Recommendation.HOLD; //stub
    }
}
