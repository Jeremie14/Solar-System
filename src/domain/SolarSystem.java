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
                35.0,
                35.0,
                0.0,
                0.0,
                0.0,
                0.0,
                Color.YELLOW
        ));

        planets.add(new Planet(
                "Mercury",
                4.0,
                4.0,
                4.091,
                88.0,
                40.0,
                40.0,
                Color.GRAY
        ));

        planets.add(new Planet(
                "Venus",
                7.0,
                7.0,
                1.600,
                225.0,
                65.0,
                65.0,
                Color.ORANGE
        ));

        planets.add(new Planet(
                "Earth",
                8.0,
                8.0,
                0.986,
                365.25,
                90.0,
                90.0,
                Color.BLUE
        ));

        planets.add(new Planet(
                "Mars",
                5.0,
                5.0,
                0.524,
                687.0,
                120.0,
                120.0,
                Color.RED
        ));

        planets.add(new Planet(
                "Jupiter",
                20.0,
                20.0,
                0.083,
                4333.0,
                200.0,
                200.0,
                new Color(210, 180, 140)
        ));

        planets.add(new Planet(
                "Saturn",
                17.0,
                17.0,
                0.033,
                10759.0,
                280.0,
                280.0,
                Color.YELLOW
        ));

        planets.add(new Planet(
                "Uranus",
                12.0,
                12.0,
                0.012,
                30687.0,
                360.0,
                360.0,
                Color.CYAN
        ));

        planets.add(new Planet(
                "Neptune",
                12.0,
                12.0,
                0.006,
                60190.0,
                430.0,
                430.0,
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
