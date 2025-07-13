package model;

import java.time.LocalDate;

/**
 * Immutable OHLC (Open, high, low, close) record for one trading day of a stock
 */
public class PriceBar {

    private final LocalDate date;
    private final double open;
    private final double high;
    private final double low;
    private final double close;
    
    /**
    * REQUIRES: high >= low, date is not null
    * EFFECTS : Constructs a immutable price bar with open, close, high, low 
    * metrics for a given date
    */
    public PriceBar(LocalDate date, double open, double high, double low, double close) {
        this.date = date;
        this.open = open;
        this.high = high;
        this.low = low;
        this.close = close;
    }

    /**
     * EFFECTS: Returns the date of the price bar
     */
    public LocalDate getDate() {
        return date;
    }

    /**
     * EFFECTS: Returns the open price of the price bar
     */
    public double getOpen() {
        return open;
    }

    /**
    * EFFECTS: Returns the max price of the price bar
    */
    public double getHigh() {
        return high;
    }

    /**
    * EFFECTS: Returns the min price of the price bar
    */
    public double getLow() {
        return low;
    }

    /**
    * EFFECTS: Returns the close price of the price bar
    */
    public double getClose() {
        return close;
    }
}
