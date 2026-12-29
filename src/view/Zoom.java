package view;

public class Zoom {

    private static final double DEFAULT_ZOOM = 1.0;
    private static final double MIN_ZOOM = 0.2;
    private static final double MAX_ZOOM = 100.0;
    private static final double ZOOM_FACTOR = 1.1;

    private double zoom = DEFAULT_ZOOM;
    private double offsetX = 0.0;
    private double offsetY = 0.0;

    public void zoomBy(double wheelRotation, double mouseX, double mouseY, double centerX, double centerY) {
        if (!Double.isFinite(wheelRotation) || !Double.isFinite(mouseX) || !Double.isFinite(mouseY) || !Double.isFinite(centerX) || !Double.isFinite(centerY)) {
            throw new IllegalArgumentException("Camera parameters must be finite");
        }

        double oldZoom = zoom;
        double newZoom = zoom * Math.pow(ZOOM_FACTOR, -wheelRotation);
        newZoom = Math.max(MIN_ZOOM, Math.min(MAX_ZOOM, newZoom));

        double ratio = newZoom / oldZoom;

        offsetX += (centerX + offsetX - mouseX) * (ratio - 1.0);
        offsetY += (centerY + offsetY - mouseY) * (ratio - 1.0);

        zoom = newZoom;
    }

    public double getZoom() {
        return zoom;
    }

    public double getOffsetX() {
        return offsetX;
    }

    public double getOffsetY() {
        return offsetY;
    }

    public void reset() {
        zoom = DEFAULT_ZOOM;
        offsetX = 0.0;
        offsetY = 0.0;
    }

    public void pan(double deltaX, double deltaY) {
        offsetX += deltaX;
        offsetY += deltaY;
    }
}
