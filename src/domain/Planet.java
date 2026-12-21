package domain;

import java.awt.Color;

public class Planet {

    private final String name;
    private final double radiusX;
    private final double radiusY;
    private final Orbit orbit;
    private final Color color;

    public Planet(String name,
                  double radiusX,
                  double radiusY,
                  Orbit orbit,
                  Color color) {

        this.name = name;
        this.radiusX = radiusX;
        this.radiusY = radiusY;
        this.orbit = orbit;
        this.color = color;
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

    public boolean hasOrbit() {
        return orbit != null;
    }
}
