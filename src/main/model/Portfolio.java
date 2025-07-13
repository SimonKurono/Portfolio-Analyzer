package model;

import java.util.*;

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
    }

    /**
     * REQUIRES: stock is not null and is not already in portfolio
     * MODIFIES: this
     * EFFECTS : Adds stock to the portfolio
     */
    public void addStock(Stock stock) {
        portfolioList.add(stock);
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
                portfolioList.remove(stock);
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
     * EFFECTS : Checks if the current portfolio includes a stock
     *           with given ticker 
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
     */
    public Stock get(String ticker) {
        for (Stock stock : portfolioList) {
            if (ticker.equalsIgnoreCase(stock.getTicker())) {
                return stock;
            }
        }
        return null;
    }
}
