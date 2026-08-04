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
                24.4,
                24.4,
                4.091,
                88.0,
                0.774,
                0.769,
                Color.GRAY
        ));

        planets.add(new Planet(
                "Venus",
                60.5,
                60.5,
                1.600,
                225.0,
                1.449,
                1.449,
                Color.ORANGE
        ));

        planets.add(new Planet(
                "Earth",
                63.8,
                63.6,
                0.986,
                365.25,
                2.00,
                2.00,
                Color.BLUE
        ));

        planets.add(new Planet(
                "Mars",
                34.0,
                33.8,
                0.524,
                687.0,
                3.048,
                3.041,
                Color.RED
        ));

        planets.add(new Planet(
                "Jupiter",
                71.49,
                66.85,
                0.083,
                4333.0,
                10.404,
                10.393,
                new Color(210, 180, 140)
        ));

        planets.add(new Planet(
                "Saturn",
                60.27,
                54.36,
                0.033,
                10759.0,
                19.166,
                19.146,
                Color.YELLOW
        ));

        planets.add(new Planet(
                "Uranus",
                25.56,
                24.97,
                0.012,
                30687.0,
                38.338,
                38.383,
                Color.CYAN
        ));

        planets.add(new Planet(
                "Neptune",
                24.76,
                24.34,
                0.006,
                60190.0,
                60.099,
                60.091,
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
