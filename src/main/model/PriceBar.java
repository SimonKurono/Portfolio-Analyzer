package model;
import java.util.*;
import java.time.LocalDate;

/*
 * OHLC record for one trading day of a stock
 */
public class PriceBar {

    public final LocalDate date;
    public final double open;
    public final double high;
    public final double low;
    public final double close;
    
    /*
    * REQUIRES: high >= low
    * EFFECTS : Constructs a immutable price bar with open, close, high, low 
    * metrics for a given date
    */
    public PriceBar(LocalDate date, double open, double high, double low, double close){
        this.date = date;
        this.open = open;
        this.high = high;
        this.low = low;
        this.close = close;
    }
}
