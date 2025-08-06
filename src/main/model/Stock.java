package model;

import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;

import org.json.JSONObject;
import org.json.JSONArray;

/**
 * Represents a single publicly traded equity that is made up of pricebars
 */
public class Stock {
    private final String ticker;
    private final List<PriceBar> priceHistory;
    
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
     *           previous bar's date (if previously not empty)
     * MODIFIES: this
     * EFFECTS : appends a new PriceBar to the history
     */
    public void addPriceBar(PriceBar pb) {
        priceHistory.add(pb);
        EventLog.getInstance().logEvent(new Event("Pricebar added to " + ticker));
    }

    /**
     * REQUIRES: priceWindow.size()>0 and not null
     * EFFECTS : calculates and returns the average closing
     *           of a given window
     */
    public double getAvgClose(List<PriceBar> priceWindow) {
        double total = 0;
        for (PriceBar pb : priceWindow) {
            total += pb.getClose();
        }

        return total / priceWindow.size();
    }

    /**
     * REQUIRES: to date must be strictly greater than from date,
     *           PriceHistory != null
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
     * REQUIRES: priceWindow.size()>0 and not null
     * EFFECTS : calculates and returns the maximum closing price
     *           in given price window
     */
    public double getMaxClose(List<PriceBar> priceWindow) {
        double max = priceWindow.get(0).getClose();
        for (PriceBar pb : priceWindow) {
            if (pb.getClose() > max) {
                max = pb.getClose();
            }
        }
        return max;
    }

    /**
     * REQUIRES: priceWindow.size()>0 and not null
     * EFFECTS : calculates and returns the lowest closing price 
     *           in given price window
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

    /**
     * EFFECTS: Returns a JSON object of this stock
     */
    public JSONObject toJson() {
        JSONArray arr = new JSONArray();
        for (PriceBar pb : priceHistory) {
            arr.put(pb.toJson());
        }

        return new JSONObject()
            .put("ticker", ticker)
            .put("prices",arr);
    }

    /**
     * REQUIRES: obj has keys ticker and priceHistory
     * EFFECTS : returns a new Stock built from JSON data
     */
    public static Stock fromJson(JSONObject obj) {
        Stock tempStock = new Stock(obj.getString("ticker"));
        JSONArray array = obj.getJSONArray("prices");

        for (int i = 0; i < array.length(); i++) {
            tempStock.addPriceBar(PriceBar.fromJson(array.getJSONObject(i)));
        }
        return tempStock;
    }
    
}
