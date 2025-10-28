# Quantitative Stock Portfolio Analyzer

This project is a desktop application designed for CPSC 210. It allows a user to analyse and model the historical performance of various stocks using locally stored data.

---

## Project Description

### **What will the application do?**
The application lets a user build a portfolio of stocks by loading historical price data from local CSV files.  
For each holding the user can compute statistics such as average close, all-time high/low, volatility, and later in the term, visualise moving averages or naïve forecasts.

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
5. **Save** my portfolio and uploaded stock CSVs to files
6. **Load** my portfolio on re-entry to the app

---

**Event Logging**
`Sample Event Log`

Tue Aug 05 19:52:35 PDT 2025
New portfolio created

Tue Aug 05 19:52:36 PDT 2025
Ticker AAPL loaded from aapl.csv

Tue Aug 05 19:52:36 PDT 2025
Stock AAPL added to portfolio

Tue Aug 05 19:52:36 PDT 2025
Ticker MSFT loaded from msft.csv

Tue Aug 05 19:52:36 PDT 2025
Stock MSFT added to portfolio

Tue Aug 05 19:52:36 PDT 2025
Ticker TSLA loaded from tsla.csv

Tue Aug 05 19:52:36 PDT 2025
Stock TSLA added to portfolio

Tue Aug 05 19:52:39 PDT 2025
Removed AAPLfrom portfolio

Tue Aug 05 19:52:41 PDT 2025
Removed MSFTfrom portfolio

Tue Aug 05 19:52:57 PDT 2025
Ticker META loaded from META.csv

Tue Aug 05 19:52:57 PDT 2025
Stock META added to portfolio

Tue Aug 05 19:53:25 PDT 2025
New portfolio created

Tue Aug 05 19:53:25 PDT 2025
Stock AAPL added to portfolio

Tue Aug 05 19:53:25 PDT 2025
Stock TSLA added to portfolio

Tue Aug 05 19:53:25 PDT 2025
Stock META added to portfolio

Tue Aug 05 19:53:25 PDT 2025
Stock TLT added to portfolio

Tue Aug 05 19:53:25 PDT 2025
Portfolio cleared

Tue Aug 05 19:53:25 PDT 2025
Stock AAPL added to portfolio

Tue Aug 05 19:53:25 PDT 2025
Stock TSLA added to portfolio

Tue Aug 05 19:53:25 PDT 2025
Stock META added to portfolio

Tue Aug 05 19:53:25 PDT 2025
Stock TLT added to portfolio

Tue Aug 05 19:53:29 PDT 2025
Removed AAPLfrom portfolio

## Reflection

If I had another development cycle, I would first extract a dedicated PortfolioRepository layer that encapsulates all persistence concerns (JSON reading/writing, CSV ingestion, future database support).  Right now those responsibilities are scattered between the UI layer (PortfolioCard) and the persistence package.  Moving file‑system logic behind a repository interface would let the UI depend only on an in‑memory PortfolioService, while tests could swap in a memory‑only stub.  This refactoring follows the Single Responsibility Principle and prepares the codebase for a potential switch to a REST backend without touching Swing classes or domain models.

A second improvement would be to introduce the Observer pattern between the model (Portfolio, Stock) and the UI cards.  Currently, each UI component manually refreshes itself after every possible change, which creates tight coupling and risks missed updates.  By making Portfolio an Observable (or publishing domain events with a lightweight event bus), UI objects could simply subscribe to updates and react automatically.  This decouples presentation from business logic, simplifies state management, and makes it easier to add features like real‑time price streaming or a headless CLI that shares the same model layer.
