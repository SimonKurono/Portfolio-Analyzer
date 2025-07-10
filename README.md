# *Quantitative Stock Portfolio Analyzer*

This project is a desktop application designed for CPSC 210. It allows a user to analyze and model the historical performance of various stocks using locally stored data. Ideally, a user will be able to upload a CSV file of a stock's historical data, and this program will output key metrics such as volatility, moving averages, and returns.

## **Project Description**

*   ### *What will the application do?* ###
    The application will allow a user to build a portfolio of stocks by loading historical price data from local CSV files. Once stocks are added, the user can perform various quantitative analyses, such as calculating average prices, identifying peak and trough values, volatility, and eventually running a simple predictive model to forecast future price movements. In later phases, it will visualize this data.

*   ### *Who will use it?* ###
    This application is for student investors, hobbyist quants, or anyone interested in learning the basics of financial data analysis and modeling without needing complex software or live data feeds. It is essentially a sandbox for testing simple trading or analysis ideas.

*   ### *Why is this project of interest to you?* ###
    I have a strong interest in finance and its intersection with computer science. I am thinking of pursuing a career in quantitative research and financial modeling, and this project is a perfect opportunity to combine those interests with software design principles. Building a tool that can parse data, perform calculations, and present results is a practical and challenging exercise that I believe will be very rewarding and a great piece to have in my portfolio of projects. 

---

## **User Stories**

As a **user**, I want to be able to:

*   Add a new stock to my portfolio by specifying a ticker symbol (**e.g., AAPL**) and providing the path to a local CSV file containing its historical price data. (For phase 1, the certain stocks and their data will be stored in the Java file, and the user will select from those)
*   View a list of all the stocks currently loaded in my portfolio, identified by their ticker symbols.
*   Select a stock from my portfolio and calculate a key statistic, such as its all-time high price or its average closing price. Additionally, be able to select a certain time period and receive a graph or table for the predicted stock prices. 
*   Remove a stock from my portfolio.


