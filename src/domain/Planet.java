package domain;

import java.awt.Color;

public class Planet {

    private static final double GRAVITATIONAL_CONSTANT = 6.67430e-11;
    private static final double METERS_PER_KILOMETER = 1000.0;
    private static final double KG_M3_PER_G_CM3 = 1000.0;

    private final String name;
    private final double radiusX;
    private final double radiusY;
    private final Orbit orbit;
    private final Color color;
    private final PlanetType type;
    private final double physicalRadiusKm;
    private final double massKg;
    private final double rotationPeriodHours;

    public Planet(String name, double radiusX, double radiusY, Orbit orbit, Color color,
                  PlanetType type, double physicalRadiusKm, double massKg, double rotationPeriodHours) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Planet name must not be null or blank");
        }
        if (color == null) {
            throw new IllegalArgumentException("Planet color must not be null");
        }
        if (type == null) {
            throw new IllegalArgumentException("Planet type must not be null");
        }
        if (type != PlanetType.STAR && orbit == null) {
            throw new IllegalArgumentException("A planet must have an orbit");
        }
        if (!Double.isFinite(rotationPeriodHours) || rotationPeriodHours == 0.0) {
            throw new IllegalArgumentException("Rotation period must be finite and non-zero");
        }

        validatePositiveFinite(radiusX, "Radius X");
        validatePositiveFinite(radiusY, "Radius Y");
        validatePositiveFinite(physicalRadiusKm, "Physical radius");
        validatePositiveFinite(massKg, "Mass");

        this.name = name;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.orbit = orbit;
        this.color = color;
        this.type = type;
        this.physicalRadiusKm = physicalRadiusKm;
        this.massKg = massKg;
        this.rotationPeriodHours = rotationPeriodHours;
    }

    private static void validatePositiveFinite(double value, String parameterName) {
        if (!Double.isFinite(value) || value <= 0.0) {
            throw new IllegalArgumentException(parameterName + " must be positive and finite");
        }
    }

    public String getName() {
        return name;
    }

    public double getRadiusX() {
        return radiusX;
    }

    public double getRadiusY() {
        return radiusY;
    }

    public Orbit getOrbit() {
        return orbit;
    }

    public Color getColor() {
        return color;
    }

    public PlanetType getType() {
        return type;
    }

    public double getPhysicalRadiusKm() {
        return physicalRadiusKm;
    }

    public double getMeanDiameterKm() {
        return physicalRadiusKm * 2.0;
    }

    public double getMassKg() {
        return massKg;
    }

    public double getRotationPeriodHours() {
        return rotationPeriodHours;
    }

    public double getSurfaceGravity() {
        double radiusMeters = physicalRadiusKm * METERS_PER_KILOMETER;
        return GRAVITATIONAL_CONSTANT * massKg / (radiusMeters * radiusMeters);
    }

    public double getMeanDensity() {
        double radiusMeters = physicalRadiusKm * METERS_PER_KILOMETER;
        double volume = (4.0 / 3.0) * Math.PI * Math.pow(radiusMeters, 3);
        return massKg / volume / KG_M3_PER_G_CM3;
    }

    public boolean hasOrbit() {
        return orbit != null;
    }

    public Position getPosition(double elapsedDays) {
        if (!Double.isFinite(elapsedDays) || elapsedDays < 0.0) {
            throw new IllegalArgumentException("Elapsed days must be non-negative and finite");
        }
        if (!hasOrbit()) {
            return new Position(0.0, 0.0);
        }
        return orbit.getPosition(elapsedDays);
    }
}
