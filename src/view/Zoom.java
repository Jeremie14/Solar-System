package view;

public class Zoom {

    private static final double DEFAULT_ZOOM = 1.0;
    private static final double MIN_ZOOM = 0.2;
    private static final double MAX_ZOOM = 10.0;
    private static final double ZOOM_FACTOR = 1.1;

    private double zoom = DEFAULT_ZOOM;

    public void zoomIn() {
        setZoom(zoom * ZOOM_FACTOR);
    }

    public void zoomOut() {
        setZoom(zoom / ZOOM_FACTOR);
    }

    public void setZoom(double zoom) {
        if (!Double.isFinite(zoom) || zoom <= 0.0) {
            throw new IllegalArgumentException("Zoom must be positive and finite");
        }
        this.zoom = Math.max(MIN_ZOOM, Math.min(MAX_ZOOM, zoom));
    }

    public double getZoom() {
        return zoom;
    }

    public void reset() {
        zoom = DEFAULT_ZOOM;
    }

    public void zoomBy(double wheelRotation) {
        setZoom(zoom * Math.pow(ZOOM_FACTOR, -wheelRotation));
    }
}
