import javax.swing.*;
import javax.swing.plaf.basic.BasicSplitPaneUI;
import javax.swing.plaf.basic.BasicSplitPaneDivider;
import java.awt.*;

import view.Parameters;
import view.SystemDisplay;
import view.SimulationTimer;
import domain.Controleur;

public class Main {

    private static final Dimension WINDOW_SIZE = new Dimension(1280, 900);
    private static final Dimension MIN_WINDOW_SIZE = new Dimension(800, 500);
    private static final Dimension MIN_DISPLAY_SIZE = new Dimension(200, 0);

    private static final Color DIVIDER_BACKGROUND = new Color(51, 65, 85);
    private static final Color DIVIDER_HANDLE = new Color(148, 163, 184);

    private static final int DIVIDER_SIZE = 8;
    private static final int HANDLE_WIDTH = 4;
    private static final int HANDLE_HEIGHT = 40;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame window = new JFrame("Solar System Simulator");
            Controleur controleur = new Controleur();

            window.setSize(WINDOW_SIZE);
            window.setMinimumSize(MIN_WINDOW_SIZE);
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setLayout(new BorderLayout());

            SystemDisplay systemDisplay = new SystemDisplay(controleur);
            Parameters parameters = new Parameters(controleur, systemDisplay::resetCamera);
            systemDisplay.addPropertyChangeListener("selectedPlanet", event -> parameters.updateSelectedPlanet());
            SimulationTimer simulationTimer = new SimulationTimer(controleur, systemDisplay, parameters);

            systemDisplay.setMinimumSize(MIN_DISPLAY_SIZE);

            JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, parameters, systemDisplay);

            splitPane.setContinuousLayout(true);
            splitPane.setResizeWeight(0.0);
            splitPane.setOneTouchExpandable(false);
            splitPane.setBorder(null);

            splitPane.setUI(new BasicSplitPaneUI() {
                @Override
                public BasicSplitPaneDivider createDefaultDivider() {
                    return new BasicSplitPaneDivider(this) {
                        @Override
                        public void paint(Graphics g) {
                            Graphics2D g2 = (Graphics2D) g.create();

                            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                            g2.setColor(DIVIDER_BACKGROUND);
                            g2.fillRect(0, 0, getWidth(), getHeight());

                            g2.setColor(DIVIDER_HANDLE);

                            int x = (getWidth() - HANDLE_WIDTH) / 2;
                            int y = (getHeight() - HANDLE_HEIGHT) / 2;

                            g2.fillRoundRect(x, y, HANDLE_WIDTH, HANDLE_HEIGHT, HANDLE_WIDTH, HANDLE_WIDTH);
                            g2.dispose();
                        }
                    };
                }
            });

            splitPane.setDividerSize(DIVIDER_SIZE);
            splitPane.setDividerLocation(parameters.getPreferredSize().width);

            window.add(splitPane, BorderLayout.CENTER);
            window.setLocationRelativeTo(null);
            window.setVisible(true);

            simulationTimer.start();
        });
    }
}
