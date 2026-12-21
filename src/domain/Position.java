package domain;

public record Position(double x, double y) {
    public double distanceFromOrigin() {
        return Math.hypot(x, y);
    }
}
