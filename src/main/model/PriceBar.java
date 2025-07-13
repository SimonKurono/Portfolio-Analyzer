package model;

import java.time.LocalDate;

/*
 * OHLC record for one trading day of a stock
 */
public class PriceBar {

    private LocalDate date;
    private double open;
    private double high;
    private double low;
    private double close;
    
    /*
    * REQUIRES: high >= low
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

    /*
     * EFFECTS: Returns the date of the price bar
     */
    public LocalDate getDate() {
        return date;
    }

    /*
     * EFFECTS: Returns the open price of the price bar
     */
    public double getOpen() {
        return open;
    }

    /*
    * EFFECTS: Returns the max price of the price bar
    */
    public double getHigh() {
        return high;
    }

    /*
    * EFFECTS: Returns the min price of the price bar
    */
    public double getLow() {
        return low;
    }

    /*
    * EFFECTS: Returns the close price of the price bar
    */
    public double getClose() {
        return close;
    }
}
