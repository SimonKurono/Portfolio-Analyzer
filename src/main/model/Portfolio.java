package model;
import java.util.*;

import model.Stock;
import model.PriceBar;

public class Portfolio {
    private List<Stock> portfolio;
    
    /*
     * EFFECTS: Constructs a new portfolio with no stocks
     */
    public Portfolio(){
        portfolio = new ArrayList<>();
    }

    /*
     * REQUIRES: stock is not null and is not already in portfolio
     * MODIFIES: this
     * EFFECTS : Adds stock to the portfolio
     */
    public void addStock(Stock stock){
        portfolio.add(stock);
    }

    /*
     * REQUIRES: stock is not null and is in the portfolio
     * MODIFIES: this
     * EFFECTS : Removes stock from the portfolio
     */
    public void removeStock(Stock stock){
        int index = portfolio.indexOf(stock);
        portfolio.remove(index);
    }

    public List<Stock> getPortfolio(){
        return portfolio;
    }
}
