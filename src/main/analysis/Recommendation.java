package analysis;

/**
 * Possible outcomes of an analysis strategy.
 * BUY indicates long entry
 * HOLD = indifferent
 * SELL indicates exit or short entry
 */
public enum Recommendation {
    BUY, 
    HOLD, 
    SELL
}
