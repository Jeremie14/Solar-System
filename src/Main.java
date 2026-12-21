import javax.swing.*;
import javax.swing.plaf.basic.BasicSplitPaneUI;
import javax.swing.plaf.basic.BasicSplitPaneDivider;
import java.awt.*;

import view.Parameters;
import view.SystemDisplay;
import domain.Controleur;
import view.SimulationTimer;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame window = new JFrame("Solar System Simulator");

            Controleur controleur = new Controleur();

            window.setSize(800, 600);
            window.setMinimumSize(new Dimension(600, 400));
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setLayout(new BorderLayout());

            Parameters parameter = new Parameters();
            SystemDisplay systemDisplay = new SystemDisplay(controleur);
            SimulationTimer simulationTimer = new SimulationTimer(controleur, systemDisplay);

            parameter.setMinimumSize(new Dimension(220, 0));
            systemDisplay.setMinimumSize(new Dimension(200, 0));
            JSplitPane splitPane = new JSplitPane(
                    JSplitPane.HORIZONTAL_SPLIT,
                    parameter,
                    systemDisplay
            );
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

                            g2.setRenderingHint(
                                    RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                            g2.setColor(new Color(51, 65, 85));
                            g2.fillRect(0, 0, getWidth(), getHeight());
                            g2.setColor(new Color(148, 163, 184));
                            int x = getWidth() / 2;
                            int y = getHeight() / 2;
                            g2.fillRoundRect(x - 2, y - 20, 4, 40, 4, 4);
                            g2.dispose();
                        }
                    };
                }
            });

            splitPane.setDividerSize(10);
            splitPane.setDividerLocation(260);

            window.add(splitPane, BorderLayout.CENTER);

            window.setLocationRelativeTo(null);
            window.setVisible(true);

            controleur.startSimulation();
            simulationTimer.start();
        });
    }
}