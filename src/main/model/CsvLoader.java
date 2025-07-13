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
        //contrustor not needed as this is just a utility
    }          
    /**
     * EFFECTS: loads the CSV at file into a new Stock whose
     *          ticker is ticker.
     */
    public static Stock load(Path file, String ticker) throws IOException {
        Stock stock = new Stock(ticker);
        List<String> lines = Files.readAllLines(file);

        for (String line : lines) {
            
            if (line.isBlank()) continue;

            String[] p = line.split(",");
            LocalDate d  = LocalDate.parse(p[0]);
            double open  = Double.parseDouble(p[1]);
            double high  = Double.parseDouble(p[2]);
            double low   = Double.parseDouble(p[3]);
            double close = Double.parseDouble(p[4]);

            stock.addPriceBar(new PriceBar(d, open, high, low, close));
        }
        return stock;
    }

    /**
     * CONVENIENCE: assumes the file lives in <code>data/&lt;ticker&gt;.csv</code>
     *               (lower-case file name).
     * EFFECTS: Returns a stock with all data parsed from given CSV file
     *          (lower-case file name)
     */
    public static Stock loadFromDataFolder(String ticker) throws IOException {
        Path path = Paths.get("data", ticker.toLowerCase() + ".csv");
        return load(path, ticker);
    }
}
