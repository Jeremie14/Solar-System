package view;

import domain.Controleur;
import domain.Position;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;

public class SystemDisplay extends JPanel {

    private static final Color ORBIT_COLOR = new Color(65, 65, 65);
    private static final double MARGIN = 25.0;

    private final Controleur controleur;
    private final PlanetRenderer planetRenderer = new PlanetRenderer();
    private final Zoom zoom = new Zoom();

    public SystemDisplay(Controleur controleur) {
        this.controleur = controleur;
        setBackground(Color.BLACK);

        addMouseWheelListener(event -> {
            zoom.zoomBy(event.getPreciseWheelRotation(), event.getX(), event.getY(), getWidth() / 2.0, getHeight() / 2.0);
            repaint();
        });
    }

    public void resetCamera() {
        zoom.reset();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        double centerX = getWidth() / 2.0 + zoom.getOffsetX();
        double centerY = getHeight() / 2.0 + zoom.getOffsetY();

        double scale = calculateScale() * zoom.getZoom();

        drawOrbits(g2, centerX, centerY, scale);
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

            double orbitCenterX = centerX + c;
            double orbitCenterY = centerY;

            double x = orbitCenterX - a;
            double y = orbitCenterY - b;

            Ellipse2D.Double orbit = new Ellipse2D.Double(x, y, 2 * a, 2 * b);
            g2.draw(orbit);
        }
    }

    private void drawPlanets(Graphics2D g2, double centerX, double centerY, double scale) {
        for (int i = 0; i < controleur.getNumberOfPlanets(); i++) {
            double sizeX = controleur.getRadiusX(i) * zoom.getZoom();
            double sizeY = controleur.getRadiusY(i) * zoom.getZoom();

            Position position = controleur.getPlanetPosition(i);

            double planetX = centerX + position.x() * scale;
            double planetY = centerY - position.y() * scale;

            int width = Math.max(1, (int) Math.round(sizeX));
            int height = Math.max(1, (int) Math.round(sizeY));

            planetRenderer.drawPlanet(g2, controleur.getName(i), (int) Math.round(planetX), (int) Math.round(planetY), width, height);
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

        return Math.max(0.0, Math.min(1.0, Math.min(scaleX, scaleY)));
    }
}
