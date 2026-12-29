package view;

import domain.Controleur;
import domain.Position;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

public class SystemDisplay extends JPanel {

    private static final Color ORBIT_COLOR = new Color(65, 65, 65);
    private static final double MARGIN = 25.0;

    private final Controleur controleur;
    private final PlanetRenderer planetRenderer = new PlanetRenderer();
    private final Zoom zoom = new Zoom();

    private int lastMouseX;
    private int lastMouseY;
    private boolean isPanning = false;

    public SystemDisplay(Controleur controleur) {
        this.controleur = controleur;
        setBackground(Color.BLACK);

        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent event) {
                if (!isPanning) {
                    return;
                }

                int deltaX = event.getX() - lastMouseX;
                int deltaY = event.getY() - lastMouseY;

                zoom.pan(deltaX, deltaY);

                lastMouseX = event.getX();
                lastMouseY = event.getY();

                repaint();
            }
        });

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent event) {
                if (SwingUtilities.isLeftMouseButton(event)) {
                    selectPlanetAt(event.getX(), event.getY());
                }
            }

            @Override
            public void mousePressed(MouseEvent event) {
                if (SwingUtilities.isRightMouseButton(event)) {
                    lastMouseX = event.getX();
                    lastMouseY = event.getY();
                    isPanning = true;
                }
            }

            @Override
            public void mouseReleased(MouseEvent event) {
                if (SwingUtilities.isRightMouseButton(event)) {
                    isPanning = false;
                }
            }
        });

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
            Ellipse2D.Double bounds = getPlanetBounds(i, centerX, centerY, scale);
            int width = (int) bounds.width;
            int height = (int) bounds.height;
            planetRenderer.drawPlanet(g2, controleur.getName(i),
                    (int) bounds.x + width / 2, (int) bounds.y + height / 2, width, height);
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

    private Ellipse2D.Double getPlanetBounds(int index) {
        double centerX = getWidth() / 2.0 + zoom.getOffsetX();
        double centerY = getHeight() / 2.0 + zoom.getOffsetY();
        return getPlanetBounds(index, centerX, centerY, calculateScale() * zoom.getZoom());
    }

    private Ellipse2D.Double getPlanetBounds(int index, double centerX, double centerY, double scale) {
        double zoomFactor = zoom.getZoom();
        Position position = controleur.getPlanetPosition(index);
        int planetX = (int) Math.round(centerX + position.x() * scale);
        int planetY = (int) Math.round(centerY - position.y() * scale);
        int width = Math.max(1, (int) Math.round(controleur.getRadiusX(index) * zoomFactor));
        int height = Math.max(1, (int) Math.round(controleur.getRadiusY(index) * zoomFactor));

        return new Ellipse2D.Double(planetX - width / 2, planetY - height / 2, width, height);
    }

    private void selectPlanetAt(double mouseX, double mouseY) {
        for (int i = controleur.getNumberOfPlanets() - 1; i >= 0; i--) {
            if (!controleur.hasOrbit(i)) {
                continue;
            }

            Ellipse2D.Double bounds = getPlanetBounds(i);
            if (bounds.contains(mouseX, mouseY)) {
                var previous = controleur.getSelectedPlanet();
                controleur.selectPlanet(controleur.getPlanets().get(i));
                firePropertyChange("selectedPlanet", previous, controleur.getSelectedPlanet());
                return;
            }
        }
    }
}
