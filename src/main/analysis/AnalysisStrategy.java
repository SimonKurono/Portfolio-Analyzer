package analysis;

import model.Stock;

/**
 * Common interface for quantitative analysis strategies.
 */
public interface AnalysisStrategy {

    /**
     * REQUIRES: stock != null, stock.getHistory().size() >= needed window
     * EFFECTS : returns a BUY/SELL/HOLD recommendation for stock
     */
    public Recommendation analyze(Stock stock);
}
