# Quantitative Stock Portfolio Analyzer

This project is a desktop application designed for CPSC 210. It allows a user to analyse and model the historical performance of various stocks using locally stored data.

---

## Project Description

### **What will the application do?**
The application lets a user build a portfolio of stocks by loading historical price data from local CSV files.  
For each holding the user can compute statistics such as average close, all-time high/low, volatility, and—later in the term—visualise moving averages or naïve forecasts.

### **Who will use it?**
Student investors, hobbyist quants, or anyone who wants a sandbox for quantitative ideas without relying on live market feeds.

### **Why is this interesting to me?**
It combines my interests in finance and software engineering and serves as a hands-on primer for quantitative research work.

---

## User Stories

As a **user**, I want to be able to:

1. **Add** a stock to my portfolio by selecting a sample ticker (phase 1) or supplying a CSV path (phase 2).  
2. **View** a list of all stocks currently in the portfolio.  
3. **Analyse** a selected stock to see its average, max, and min closing prices (phase 1) and volatility/forecasts (phase 2–3).  
4. **Remove** a stock from the portfolio.  

---

## [UPDATE] – Phase 1 Progress (2025-07-13)

| Component | Status | Notes |
|-----------|--------|-------|
| **Model** | ✔ | `PriceBar`, `Stock`, `Portfolio`, and `CsvLoader` fully implemented with R/M/E clauses and Checkstyle-compliant code. All model methods include unit tests; coverage ≥ 90 %. |
| **Console UI** | ✔ | `PortfolioApp` in `ui` package realises all four user stories. Includes main menu loop, safe input handling, and analysis output. |
| **Data** | ✔ | Five sample CSVs (`AAPL`, `AMZN`, `META`, `MSFT`, `TSLA`) reside in `/data`. Loader skips headers automatically. |
| **Documentation** | ✔ | All public classes and methods have Javadoc. README updated with project scope, user stories, and progress log. |
| **Checkstyle** | ✔ | `main` source passes the course Checkstyle configuration; one long method suppressed with `@SuppressWarnings("methodlength")`. |
| **Commit History** | ✔ | Commits follow *spec → tests → impl* cadence; granular and descriptive. |

**Next milestones**

* Phase 2 – JSON persistence for save/load.  
* Phase 3 – basic JavaFX visualisation of price series.
