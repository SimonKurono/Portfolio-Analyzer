package ui;

import model.Stock;
import model.PriceBar;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Pure‑Swing line‑chart that plots the close price of a Stock
 */
public class ChartCard extends CardPanel {

    
    private Stock stock;                     
    private static final Color LINE = new Color(0x6A0DAD);
    private static final Insets PAD = new Insets(20, 40, 30, 10);

    /**
     * MODIFIES: this
     */
    public ChartCard() {
        super("");
    }

    /**
     * REQUIRES: stock may be null
     * MODIFIES: this
     * EFFECTS : stores the given stock reference and repaints the card.
     */
    public void showStock(Stock stock) {
        this.stock = stock;
        repaint();
    }

    /**
     * MODIFIES: graphics (draws into it)
     * EFFECTS : paints the rounded card (super) and, if a stock with
     *           history exists, renders its close‑price line chart; else
     *           draws the text "No data" centred.
     */
    @Override protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D graphics2d = (Graphics2D) graphics.create();
        graphics2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);

        if (stock == null || stock.getPriceHistory().isEmpty()) {
            drawCenteredText(graphics2d, "No data");
        } else {
            List<Point> pts = computePoints(getWidth(), getHeight());
            drawAxes(graphics2d, pts.get(0).x, pts.get(0).y,
                     pts.get(pts.size() - 1).x,
                     pts.stream().mapToInt(p -> p.y).max().orElse(0));
            drawPolyline(graphics2d, pts);
            drawLatestLabel(graphics2d, pts.get(pts.size() - 1));
        }
        graphics2d.dispose();
    }

    /**
     * REQUIRES: width, height > 0 and Stock != null
     * MODIFIES: none
     * EFFECTS : maps each PriceBar.getClose()} to a pixel Point
     *           inside the drawable area and returns the list.
     */
    private List<Point> computePoints(int width, int height) {
        List<PriceBar> bars = stock.getPriceHistory();
        double min = bars.stream().mapToDouble(PriceBar::getClose).min().orElse(0);
        double max = bars.stream().mapToDouble(PriceBar::getClose).max().orElse(1);
        if (max == min) {
            max = min + 1;          
        }
        int spanX = width  - PAD.left - PAD.right;
        int spanY = height - PAD.top  - PAD.bottom;
        int n     = bars.size();

        List<Point> pts = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            int x = PAD.left + (int) (i / (n - 1.0) * spanX);
            int y = PAD.top  + spanY
                    - (int) ((bars.get(i).getClose() - min) / (max - min) * spanY);
            pts.add(new Point(x, y));
        }
        return pts;
    }

    /**
     * REQUIRES: graphics not null; topAxisY <= bottomAxisY
     * MODIFIES: graphics
     * EFFECTS : draws simple X & Y axes in light gray.
     */
    private void drawAxes(Graphics2D graphics, int horizontalAxisY, int topAxisY,
                          int rightAxisX, int bottomAxisY) {
        graphics.setColor(new Color(200, 200, 200));
        graphics.drawLine(horizontalAxisY, topAxisY,  horizontalAxisY,      bottomAxisY); // Y
        graphics.drawLine(horizontalAxisY, bottomAxisY, rightAxisX, bottomAxisY); // X
    }

    /**
     * REQUIRES: graphics not null; pts.size()>=2
     * MODIFIES: graphics
     * EFFECTS : draws a poly‑line through all points using accent colour.
     */
    private void drawPolyline(Graphics2D graphics, List<Point> pts) {
        graphics.setColor(LINE);
        for (int i = 1; i < pts.size(); i++) {
            Point p0 = pts.get(i - 1);
            Point p1 = pts.get(i);
            graphics.drawLine(p0.x, p0.y, p1.x, p1.y);
        }
    }

    /**
     * REQUIRES: graphics not null; last != null}
     * MODIFIES: graphics
     * EFFECTS : writes the latest close price near the last data point.
     */
    private void drawLatestLabel(Graphics2D graphics, Point last) {
        double latest = stock.getPriceHistory()
                              .get(stock.getPriceHistory().size() - 1)
                              .getClose();
        String txt = String.format("%.2f", latest);
        graphics.setColor(Color.DARK_GRAY);
        graphics.drawString(txt, last.x - 30, PAD.top + 12);
    }

    /**
     * REQUIRES: graphics not null
     * MODIFIES: graphics
     * EFFECTS : draws txt centred in this component using gray.
     */
    private void drawCenteredText(Graphics graphics, String txt) {
        FontMetrics fontMetric = graphics.getFontMetrics();
        int posX = (getWidth()  - fontMetric.stringWidth(txt)) / 2;
        int posY = (getHeight() + fontMetric.getAscent()) / 2;
        graphics.setColor(Color.GRAY);
        graphics.drawString(txt, posX, posY);
    }
}
