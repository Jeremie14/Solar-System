package domain;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class SolarSystem {

    private final List<Planet> planets = new ArrayList<>();

    public SolarSystem() {

        // Sun
        planets.add(new Planet(
                "Sun",
                35.0,
                35.0,
                null,
                Color.YELLOW
        ));

        // Mercury
        planets.add(new Planet(
                "Mercury",
                4.0,
                4.0,
                new Orbit(40.0, 0.2056, 88.0, 57_909_000.0),
                Color.GRAY
        ));

        // Venus
        planets.add(new Planet(
                "Venus",
                7.0,
                7.0,
                new Orbit(65.0, 0.0068, 225.0, 108_210_000.0),
                Color.ORANGE
        ));

        // Earth
        planets.add(new Planet(
                "Earth",
                8.0,
                8.0,
                new Orbit(90.0, 0.0167, 365.25, 149_598_000.0),
                Color.BLUE
        ));

        // Mars
        planets.add(new Planet(
                "Mars",
                5.0,
                5.0,
                new Orbit(120.0, 0.0934, 687.0, 227_956_000.0),
                Color.RED
        ));

        // Jupiter
        planets.add(new Planet(
                "Jupiter",
                20.0,
                20.0,
                new Orbit(200.0, 0.0489, 4333.0, 778_479_000.0),
                new Color(210, 180, 140)
        ));

        // Saturn
        planets.add(new Planet(
                "Saturn",
                17.0,
                17.0,
                new Orbit(280.0, 0.0565, 10759.0, 1_433_525_000.0),
                Color.YELLOW
        ));

        // Uranus
        planets.add(new Planet(
                "Uranus",
                12.0,
                12.0,
                new Orbit(360.0, 0.0457, 30687.0, 2_872_463_000.0),
                Color.CYAN
        ));

        // Neptune
        planets.add(new Planet(
                "Neptune",
                12.0,
                12.0,
                new Orbit(430.0, 0.0113, 60190.0, 4_495_060_000.0),
                new Color(0, 0, 180)
        ));
    }

    public void addPlanet(Planet planet) {
        planets.add(planet);
    }

    public void deletePlanet(Planet planet) {
        planets.remove(planet);
    }

    public List<Planet> getPlanets() {
        return List.copyOf(planets);
    }
}
