package model;
import java.util.*;

public class Portfolio {
    private List<Stock> portfolioList;
    
    /*
     * EFFECTS: Constructs a new portfolio with no stocks
     */
    public Portfolio(){
        portfolioList = new ArrayList<>();
    }

    /*
     * REQUIRES: stock is not null and is not already in portfolio
     * MODIFIES: this
     * EFFECTS : Adds stock to the portfolio
     */
    public void addStock(Stock stock){
        portfolioList.add(stock);
    }

    /*
     * REQUIRES: stock is not null and is in the portfolio
     * MODIFIES: this
     * EFFECTS : Removes stock from the portfolio
     */
    public void removeStock(Stock stock){
        int indexOfStock = portfolioList.indexOf(stock);
        portfolioList.remove(indexOfStock);
    }

    /*
     * Return a list of stocks in the current portfolio
     */
    public List<Stock> getPortfolioList(){
        return portfolioList;
    }
}
