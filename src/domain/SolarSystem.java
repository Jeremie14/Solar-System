package domain;

import domain.Planet;

import java.util.ArrayList;
import java.util.List;


public class SolarSystem {

    private List<Planet> planets = new ArrayList<>();

    public SolarSystem() {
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
