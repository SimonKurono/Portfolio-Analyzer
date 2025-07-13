package model;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.List;

/**
 * Utility – reads a five-column CSV (date,open,high,low,close) and
 * returns a populated Stock.
 */
public final class CsvLoader {

    private CsvLoader() {
        //constructor not needed as this is just a utility
    }          
    
    /**
    * REQUIRES: file exists and ticker is valid, upper case, NYSE ticker 
    *            non-empty string
    * EFFECTS : loads the CSV at file into a new Stock whose
    *           ticker is ticker.
    */
    public static Stock load(Path file, String ticker) throws IOException {
        Stock stock = new Stock(ticker);
        List<String> lines = Files.readAllLines(file);

        for (String line : lines) {
            
            if (line.isBlank() || line.toLowerCase().startsWith("date")) {
                continue;
            }
            String[] parts = line.split(",");
            LocalDate date  = LocalDate.parse(parts[0]);
            double open  = Double.parseDouble(parts[1]);
            double high  = Double.parseDouble(parts[2]);
            double low   = Double.parseDouble(parts[3]);
            double close = Double.parseDouble(parts[4]);

            stock.addPriceBar(new PriceBar(date, open, high, low, close));
        }
        return stock;
    }

    /**
     * REQUIRES: ticker is an upper case, valid NYSE ticker (non-empty string)
     * EFFECTS : Returns a stock with all data parsed from given CSV file
     *           (lower-case file name)
     */
    public static Stock loadFromDataFolder(String ticker) throws IOException {
        Path path = Paths.get("data", ticker.toLowerCase() + ".csv");
        return load(path, ticker);
    }
}
