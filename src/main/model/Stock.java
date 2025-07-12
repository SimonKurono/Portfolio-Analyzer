package model;
import java.util.*;
import java.time.LocalDate;

/**
 * Represents a single publicly traded equity
 */
public class Stock {
    private String ticker;
    private List<PriceBar> history;
    
    /**
     * REQUIRES: Valid non-emmpty, all uppercase NYSE ticker (i.e. 'AAPL')
     * EFFECTS : Constructs a stock with given ticker and empty price history
     */
    public Stock(String ticker) {
        this.ticker = ticker;
        history = new ArrayList<>();
    }

    /**
     * REQUIRES: PriceBar.date is strictly greater then the
     * last bar's date (if previously not empty)
     * MODIFIES: this
     * EFFECTS : appends a new PriceBar to the history
     */
    public void addPriceBar(PriceBar pb){
        history.add(pb);
    }

    /**
     * EFFECTS: calculates and returns the average closing
     * of the stocks entire history
     */
    public double getAvgClose(){
        return 0; //stub
    }

    /**
     * REQUIRES: to date must be strictly greater than from date
     * EFFECTS : Returns sub-list of Price Bars from <= date <= to,
     * in preserved order
     */
    public List<PriceBar> window(LocalDate from, LocalDate to){
        return null; //stub
    }

    public String getTicker(){
        return ticker;
    }

    /**
     * EFFECTS: calculates and returns the maximum closing
     * of the stocks entire history
     */
    private int getHigh(){
        return 0; //stub
    }

    /**
     * EFFECTS: calculates and returns the lowest closing
     * of the stocks entire history
     */
    private int getLow(){
        return 0; //stub
    }

    /**
     * EFFECTS: returns the stocks entire history as a PriceBar
     */
    public List<PriceBar> getHistory(){
        return history; //stub
    }

    


    
}
