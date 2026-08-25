package domain;

import domain.Planet;
import domain.SolarSystem;
import domain.Simulator;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Timer;

public class Controleur {

    private SolarSystem solarSystem;
    private Simulator simulator;

    public Controleur() {
        solarSystem = new SolarSystem();
    }

    public List<Planet> getPlanets() {
        return solarSystem.getPlanets();
    }

    public double getDistanceX(int index) {
        return solarSystem.getPlanets().get(index).getDistanceFromSunX();
    }

    public double getDistanceY(int index) {
        return solarSystem.getPlanets().get(index).getDistanceFromSunY();
    }

    public double getRadiusX(int index) {
        return solarSystem.getPlanets().get(index).getRadiusX();
    }

    public double getRadiusY(int index) {
        return solarSystem.getPlanets().get(index).getRadiusY();
    }

    public Color getColor(int index) {
        return solarSystem.getPlanets().get(index).getColor();
    }

    public int getNumberOfPlanets() {
        return solarSystem.getPlanets().size();
    }

    public String getName(int index){return solarSystem.getPlanets().get(index).getName();}
    
    public Timer getTimer(){
        return simulator.timerSimulation();
    }
}
