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

## [UPDATE] – Phase 2 Progress (2025-07-18)
- **Phase 2 (JSON Persistence)**
  - `toJson()` / `fromJson()` in `PriceBar`, `Stock`, `Portfolio` with full round‑trip JSON coverage  
  - `persistence/JsonWriter` and `persistence/JsonReader` helpers for **save** & **load** from `data/portfolio.json`  
  - Integrated `[s] save` and `[l] load` commands in the console UI, preserving portfolio state between runs  
  - Added `Portfolio.clear()` to support JSON‑based reload  
  - Comprehensive tests in `src/test/persistence` for both writer and reader  

- **Quantitative Analysis Framework**
  - Strategy pattern introduced via `analysis/AnalysisStrategy` interface  
  - `analysis/Recommendation` enum expanded to **BUY**, **SELL**, **HOLD**  
  - `analysis/MovingAverageStrategy` with configurable short/long windows and dead‑zone threshold  
  - Unit tests for `MovingAverageStrategy` verifying all three recommendation cases  

## [UPDATE] – Phase 1 Progress (2025-07-13)
Currently all stock data is 5y

| Component | Status | Notes |
|-----------|--------|-------|
| **Model** | done | `PriceBar`, `Stock`, `Portfolio`, and `CsvLoader` fully implemented with R/M/E clauses and Checkstyle-compliant code. All model methods include unit tests; coverage ≥ 90 %. |
| **Console UI** | done | `PortfolioApp` in `ui` package realises all four user stories. Includes main menu loop, safe input handling, and analysis output. |
| **Data** | done | Five sample CSVs (`AAPL`, `AMZN`, `META`, `MSFT`, `TSLA`) reside in `/data`. Loader skips headers automatically. |
| **Documentation** | done | All public classes and methods have Javadoc. README updated with project scope, user stories, and progress log. |
| **Checkstyle** | done | `main` source passes the course Checkstyle configuration; one long method suppressed with `@SuppressWarnings("methodlength")`. |
| **Commit History** | ipr | Commits follow *spec → tests → impl* cadence; granular and descriptive. |

**Phase 4 Task 2**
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

**Phase 4: task 3**
If I had another development cycle, I would first extract a dedicated PortfolioRepository layer that encapsulates all persistence concerns (JSON reading/writing, CSV ingestion, future database support).  Right now those responsibilities are scattered between the UI layer (PortfolioCard) and the persistence package.  Moving file‑system logic behind a repository interface would let the UI depend only on an in‑memory PortfolioService, while tests could swap in a memory‑only stub.  This refactoring follows the Single Responsibility Principle and prepares the codebase for a potential switch to a REST backend without touching Swing classes or domain models.

A second improvement would be to introduce the Observer pattern between the model (Portfolio, Stock) and the UI cards.  Currently, each UI component manually refreshes itself after every possible change, which creates tight coupling and risks missed updates.  By making Portfolio an Observable (or publishing domain events with a lightweight event bus), UI objects could simply subscribe to updates and react automatically.  This decouples presentation from business logic, simplifies state management, and makes it easier to add features like real‑time price streaming or a headless CLI that shares the same model layer.