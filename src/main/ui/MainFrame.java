package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.FontUIResource;
import com.formdev.flatlaf.FlatLightLaf;
import com.formdev.flatlaf.util.UIScale;
import java.awt.*;
import java.io.InputStream;

/**
 * Main application window.
 * Clean, modern layout inspired by Wealthsimple.
 */
public class MainFrame extends JFrame {

    // Accent colour chosen by user (#6a0dad)
    public static final Color ACCENT = Color.decode("#6A0DAD");
    // Minimum window size
    public static final Dimension MIN_SIZE = new Dimension(1024, 720);

    private final JLabel statusLabel = new JLabel("Ready");
    private final JLabel savedLabel  = new JLabel("Last saved: –");

    public MainFrame() {
        super("Portfolio Analyzer");

        installLookAndFeel();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(MIN_SIZE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(buildHeader(), BorderLayout.NORTH);
        add(buildBody(),    BorderLayout.CENTER);
        add(buildFooter(),  BorderLayout.SOUTH);
    }

    // ---------------------------------------------------------------------
    //  Look‑and‑feel & Roboto setup
    // ---------------------------------------------------------------------
    private void installLookAndFeel() {
        try {
            FlatLightLaf.setup();
            UIManager.put("Component.arc", 8);
            UIManager.put("Button.arc",    8);
            UIManager.put("Component.focusWidth", 1);
            loadRoboto();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void loadRoboto() {
        try {
            InputStream is = MainFrame.class.getResourceAsStream("/fonts/Roboto-Regular.ttf");
            if (is == null) return;  // fallback to system font
            Font roboto = Font.createFont(Font.TRUETYPE_FONT, is).deriveFont(Font.PLAIN, UIScale.scale(14));
            FontUIResource fui = new FontUIResource(roboto);
            for (Object key : UIManager.getDefaults().keySet()) {
                Object val = UIManager.get(key);
                if (val instanceof FontUIResource) {
                    UIManager.put(key, fui);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // ---------------------------------------------------------------------
    //  Header (top bar)
    // ---------------------------------------------------------------------
    private JPanel buildHeader() {
        JPanel top = new JPanel(new BorderLayout());
        top.setBorder(new EmptyBorder(8, 12, 8, 12));
        top.setBackground(Color.WHITE);

        // Left cluster: logo + title
        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        left.setOpaque(false);

        JLabel logo = new JLabel("●");
        logo.setForeground(ACCENT);
        logo.setFont(new Font("Dialog", Font.BOLD, 24));

        JLabel title = new JLabel("Portfolio Analyzer");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 18f));

        left.add(logo);
        left.add(title);

        // Right cluster: Add CSV + avatar
        JButton addCsv = new JButton("+ Add CSV");
        addCsv.addActionListener(e -> onAddCsv());

        JButton avatar = new JButton("\uD83D\uDC64"); // placeholder avatar
        avatar.setBorderPainted(false);
        avatar.setContentAreaFilled(false);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        right.setOpaque(false);
        right.add(addCsv);
        right.add(avatar);

        top.add(left, BorderLayout.WEST);
        top.add(right, BorderLayout.EAST);
        return top;
    }

    // ---------------------------------------------------------------------
    //  Body with JSplitPanes (left sidebar | main chart | right stats)
    // ---------------------------------------------------------------------
    private JSplitPane buildBody() {
        // Left sidebar placeholder (20% width)
        JPanel leftSidebar = new JPanel();
        leftSidebar.setPreferredSize(new Dimension((int) (MIN_SIZE.width * 0.20), MIN_SIZE.height));
        leftSidebar.setBorder(new EmptyBorder(8, 8, 8, 8));
        leftSidebar.add(new JLabel("Sidebar"));

        // Right sidebar placeholder (30% width starting, user‑resizable to ~25‑40%)
        JPanel rightSidebar = new JPanel();
        rightSidebar.setPreferredSize(new Dimension((int) (MIN_SIZE.width * 0.30), MIN_SIZE.height));
        rightSidebar.setBorder(new EmptyBorder(8, 8, 8, 8));
        rightSidebar.add(new JLabel("Stats"));

        // Centre area placeholder
        JPanel centre = new JPanel();
        centre.add(new JLabel("Chart Area"));

        // Split centre | right
        JSplitPane rightSplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, centre, rightSidebar);
        rightSplit.setResizeWeight(0.7);           // 70% centre, 30% right
        rightSplit.setDividerSize(6);
        rightSplit.setOneTouchExpandable(true);

        // Split left | (centre + right)
        JSplitPane mainSplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftSidebar, rightSplit);
        mainSplit.setResizeWeight(0.2);            // 20% left, 80% rest
        mainSplit.setDividerSize(6);
        mainSplit.setOneTouchExpandable(true);

        return mainSplit;
    }

    // ---------------------------------------------------------------------
    //  Footer (status bar)
    // ---------------------------------------------------------------------
    private JPanel buildFooter() {
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBorder(new EmptyBorder(4, 12, 4, 12));

        // Save / Load buttons on left
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        JButton saveBtn = new JButton("Save");
        JButton loadBtn = new JButton("Load");
        saveBtn.addActionListener(e -> onSave());
        loadBtn.addActionListener(e -> onLoad());
        buttons.add(saveBtn);
        buttons.add(loadBtn);

        // Status text on right
        JPanel status = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        status.add(statusLabel);
        status.add(new JLabel(" | "));
        status.add(savedLabel);

        bottom.add(buttons, BorderLayout.WEST);
        bottom.add(status,  BorderLayout.EAST);
        return bottom;
    }

    // ---------------------------------------------------------------------
    //  Button callbacks (TODO: replace with real logic)
    // ---------------------------------------------------------------------
    private void onAddCsv() {
        // TODO: implement file chooser & import logic
        updateStatus("Add CSV clicked");
    }

    private void onSave() {
        // TODO: implement save
        savedLabel.setText("Last saved: " + java.time.LocalDateTime.now());
        updateStatus("Portfolio saved");
    }

    private void onLoad() {
        // TODO: implement load
        updateStatus("Portfolio loaded");
    }

    private void updateStatus(String msg) {
        statusLabel.setText(msg);
    }

    // ---------------------------------------------------------------------
    //  Entry point for quick testing
    // ---------------------------------------------------------------------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
