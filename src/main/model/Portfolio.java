package model;

import java.util.List;

import java.util.ArrayList;

import org.json.JSONObject;
import org.json.JSONArray;
/** 
* Represents a user portfolio of their stocks. 
*/

public class Portfolio {
    private final List<Stock> portfolioList;
    
    /**
     * EFFECTS: Constructs a     new portfolio with no stocks
     */
    public Portfolio() {
        portfolioList = new ArrayList<>();
        EventLog.getInstance().logEvent(new Event("New portfolio created" + "\n"));
    }

    /**
     * REQUIRES: stock is not null and is not already in portfolio
     * MODIFIES: this
     * EFFECTS : Adds stock to the portfolio
     */
    public void addStock(Stock stock) {
        portfolioList.add(stock);
        EventLog.getInstance().logEvent(new Event("Stock " + stock.getTicker() + " added to portfolio" + "\n"));
    }

    /**
     * REQUIRES: ticker is a valid ticker that is in the portfolio
     *           (all uppercase)
     * MODIFIES: this
     * EFFECTS : Removes stock from the portfolio
     */
    public void removeStock(String ticker) {
        for (Stock stock : portfolioList) {
            if (stock.getTicker().equals(ticker)) {
                String removedStockTicker = stock.getTicker();
                portfolioList.remove(stock);

                EventLog.getInstance().logEvent(new Event("Removed " + removedStockTicker + "from portfolio" + "\n"));
                break;
            }
        }
    }

    /**
     * Return a list of stocks in the current portfolio
     */
    public List<Stock> getPortfolioList() {
        return portfolioList;
    }

    /**
     * REQUIRES: ticker is a valid ticker that is in the portfolio
     *           (all uppercase)
     * EFFECTS : Return true if the current portfolio includes a stock
     *           with given ticker, false otherwise
     */
    public boolean contains(String ticker) {
        for (Stock stock : portfolioList) {
            if (stock.getTicker().equals(ticker)) {
                return true;
            }
        }
        return false;
    }

    /**
     * REQUIRES: ticker is a valid ticker that is in the portfolio
     *           (all uppercase)
     * EFFECTS: Returns the Stock with the given ticker 
     *          if no stock exists in portfolio, null is returned
     */
    public Stock getStockByTicker(String ticker) {
        for (Stock stock : portfolioList) {
            if (ticker.equalsIgnoreCase(stock.getTicker())) {
                return stock;
            }
        }
        return null;
    }

    /**
     * MODIFIES: this
     * EFFECTS : Clears portfolio of all stocks
     */
    public void clear() {
        portfolioList.clear();
        EventLog.getInstance().logEvent(new Event("Portfolio cleared" + "\n"));
    }

    /**
     * EFFECTS: Returns JSON object of current portfolio
     */
    public JSONObject toJson() {
        JSONArray portfolioJsonArray = new JSONArray();
        for (Stock stock : portfolioList) {
            portfolioJsonArray.put(stock.toJson());
        }
        return new JSONObject().put("portfolio", portfolioJsonArray);
    }

    /**
     * REQUIRES: obj has key portfolio whose value is a JSONArray of Stock JSON
     *           objects produced by Stock.toJson
     * EFFECTS : Returns new Portfolio constructed from JSON data
     */
    public static Portfolio fromJson(JSONObject obj) {
        Portfolio tempPortfolio = new Portfolio();
        JSONArray portfolioJsonArray = obj.getJSONArray("portfolio");

        for (int i = 0; i < portfolioJsonArray.length(); i++) {
            tempPortfolio.addStock(Stock.fromJson(portfolioJsonArray.getJSONObject(i)));
        }

        return tempPortfolio; 
    }
}
