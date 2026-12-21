package view;

import domain.Controleur;
import domain.Position;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;

public class SystemDisplay extends JPanel {

    private final Controleur controleur;

    private static final Color ORBIT_COLOR =
            new Color(65, 65, 65);

    private static final double MARGIN = 25.0;

    public SystemDisplay(Controleur controleur) {
        this.controleur = controleur;
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        double centerX = getWidth() / 2.0;
        double centerY = getHeight() / 2.0;

        double scale = calculateScale();

        // Draw the orbital trajectories first
        drawOrbits(g2, centerX, centerY, scale);

        // Draw the celestial bodies above the orbits
        drawPlanets(g2, centerX, centerY, scale);

        g2.dispose();
    }

    private void drawOrbits(Graphics2D g2, double centerX, double centerY, double scale) {

        g2.setColor(ORBIT_COLOR);
        g2.setStroke(new BasicStroke(1.0f));

        for (int i = 0; i < controleur.getNumberOfPlanets(); i++) {

            if (!controleur.hasOrbit(i)) {
                continue;
            }

            double a = controleur.getSemiMajorAxis(i) * scale;
            double b = controleur.getSemiMinorAxis(i) * scale;
            double c = controleur.getFocalOffset(i) * scale;

            // The Sun is located at the right focus
            double orbitCenterX = centerX - c;
            double orbitCenterY = centerY;

            double x = orbitCenterX - a;
            double y = orbitCenterY - b;

            Ellipse2D.Double orbit = new Ellipse2D.Double(x, y, 2 * a, 2 * b);
            g2.draw(orbit);
        }
    }

    private void drawPlanets(Graphics2D g2, double centerX, double centerY, double scale) {

        for (int i = 0; i < controleur.getNumberOfPlanets(); i++) {

            g2.setColor(controleur.getColor(i));

            double sizeX = controleur.getRadiusX(i);
            double sizeY = controleur.getRadiusY(i);

            Position position = controleur.getPlanetPosition(i);

            double planetX = centerX + position.x() * scale;
            double planetY = centerY - position.y() * scale;

            if (controleur.hasOrbit(i)) {

                double a = controleur.getSemiMajorAxis(i) * scale;
                double c = controleur.getFocalOffset(i) * scale;

                // Initial position on the right side of the orbit
                planetX = centerX - c + a;
            }
            double x = planetX - sizeX / 2.0;
            double y = planetY - sizeY / 2.0;
            Ellipse2D.Double planet = new Ellipse2D.Double(x, y, sizeX, sizeY);
            g2.fill(planet);
        }
    }

    private double calculateScale() {

        double maxExtent = 0.0;

        for (int i = 0; i < controleur.getNumberOfPlanets(); i++) {
            if (controleur.hasOrbit(i)) {

                double a = controleur.getSemiMajorAxis(i);
                double c = controleur.getFocalOffset(i);

                maxExtent = Math.max(maxExtent, a + c);
            }
        }

        if (maxExtent == 0.0) {
            return 1.0;
        }

        double availableWidth = getWidth() / 2.0 - MARGIN;
        double availableHeight = getHeight() / 2.0 - MARGIN;

        double scaleX = availableWidth / maxExtent;
        double scaleY = availableHeight / maxExtent;

        return Math.max(0.0, Math.min(1.0, Math.min(scaleX, scaleY))
        );
    }
}
