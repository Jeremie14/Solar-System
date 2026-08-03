package domain;

import domain.Planet;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;


public class SolarSystem {

    private List<Planet> planets = new ArrayList<>();

    public SolarSystem() {
        planets.add(new Planet(
                "Sun",
                100.0,
                100.0,
                0.0,
                0.0,
                0.0,
                0.0,
                Color.YELLOW
        ));

        planets.add(new Planet(
                "Mercury",
                2.44,
                2.44,
                4.091,
                88.0,
                19.35,
                18.95,
                Color.GRAY
        ));

        planets.add(new Planet(
                "Venus",
                6.05,
                6.05,
                1.600,
                225.0,
                36.15,
                36.15,
                Color.ORANGE
        ));

        planets.add(new Planet(
                "Earth",
                6.38,
                6.36,
                0.986,
                365.25,
                50.0,
                49.95,
                Color.BLUE
        ));

        planets.add(new Planet(
                "Mars",
                3.40,
                3.38,
                0.524,
                687.0,
                76.15,
                75.80,
                Color.RED
        ));

        planets.add(new Planet(
                "Jupiter",
                71.49,
                66.85,
                0.083,
                4333.0,
                260.15,
                259.85,
                new Color(210, 180, 140)
        ));

        planets.add(new Planet(
                "Saturn",
                60.27,
                54.36,
                0.033,
                10759.0,
                477.60,
                476.20,
                Color.YELLOW
        ));

        planets.add(new Planet(
                "Uranus",
                25.56,
                24.97,
                0.012,
                30687.0,
                960.90,
                959.85,
                Color.CYAN
        ));

        planets.add(new Planet(
                "Neptune",
                24.76,
                24.34,
                0.006,
                60190.0,
                1505.35,
                1505.30,
                new Color(0, 0, 180)
        ));
    }

    public void addPlanet(Planet planet) {
        planets.add(planet);
    }

    public void deletePlanet(Planet planet){
        planets.remove(planet);
    }

    public List<Planet> getPlanets() {
        return planets;
    }
}
