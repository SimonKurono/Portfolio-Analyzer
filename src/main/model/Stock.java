package model;

import java.util.*;
import java.time.LocalDate;

/**
 * Represents a single publicly traded equity
 */
public class Stock {
    private String ticker;
    private List<PriceBar> priceHistory;
    
    /**
     * REQUIRES: Valid non-emmpty, all uppercase NYSE ticker (i.e. 'AAPL')
     * EFFECTS : Constructs a stock with given ticker and empty price history
     */
    public Stock(String ticker) {
        this.ticker = ticker;
        priceHistory = new ArrayList<>();
    }

    /**
     * REQUIRES: PriceBar.date is strictly greater then the
     * last bar's date (if previously not empty)
     * MODIFIES: this
     * EFFECTS : appends a new PriceBar to the history
     */
    public void addPriceBar(PriceBar pb) {
        priceHistory.add(pb);
    }

    /**
     * EFFECTS: calculates and returns the average closing
     * of a given windor
     */
    public double getAvgClose(List<PriceBar> priceWindow) {
        double total = 0;
        for (PriceBar pb : priceWindow) {
            total += pb.getClose();
        }

        return total / priceWindow.size();
    }

    /**
     * REQUIRES: to date must be strictly greater than from date
     * EFFECTS : Returns sub-list of Price Bars from <= date <= to,
     * in preserved order
     */
    public List<PriceBar> window(LocalDate from, LocalDate to) {
        List<PriceBar> priceHistoryInWindow = new ArrayList<>();
        boolean start = false;
        for (PriceBar pb : priceHistory) {
            if (pb.getDate().equals(from)) {
                start = true;
            }
            if (start) {
                priceHistoryInWindow.add(pb);
            }
            if (pb.getDate().equals(to)) {
                break;
            }
        }
        return priceHistoryInWindow;
    }

    /*
     * EFFECTS: Returns the ticker of the stock
     */
    public String getTicker() {
        return ticker;
    }

    /**
     * EFFECTS: calculates and returns the maximum closing price
     * of the stocks entire history
     */
    public double getMaxClose(List<PriceBar> priceWindow) {
        double max = Double.MIN_VALUE;
        for (PriceBar pb : priceWindow) {
            if (pb.getClose() > max) {
                max = pb.getClose();
            }
        }
        return max;
    }

    /**
     * EFFECTS: calculates and returns the lowest closing price 
     * of the stocks entire history
     */
    public double getMinClose(List<PriceBar> priceWindow) {
        double min = Double.MAX_VALUE;
        for (PriceBar pb : priceWindow) {
            if (pb.getClose() < min) {
                min = pb.getClose();
            }
        }
        return min;
    }

    /**
     * EFFECTS: returns the stocks entire history as a PriceBar
     */
    public List<PriceBar> getPriceHistory() {
        return priceHistory; 
    }
    
}
