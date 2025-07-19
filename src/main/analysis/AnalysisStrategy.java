package analysis;

import model.Stock;

public interface AnalysisStrategy {

    /**
     * REQUIRES: stock != null
     * EFFECTS : returns a BUY/SELL/HOLD recommendation for stock
     */
    Recommendation analyze(Stock stock);
}
