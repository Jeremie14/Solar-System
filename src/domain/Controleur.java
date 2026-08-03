package domain;

import domain.Planet;
import domain.SolarSystem;

import java.util.List;

public class Controleur {

    private SolarSystem solarSystem;

    public Controleur(){
    }

    public List<Planet> getPlanets(){
        return solarSystem.getPlanets();
    }

}
