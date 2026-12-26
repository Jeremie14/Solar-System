package domain;

import domain.Planet;
import domain.SolarSystem;
import domain.Simulator;
import domain.Planet;
import domain.Position;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Timer;

public class Controleur {

    private SolarSystem solarSystem;
    private Simulator simulator;

    public Controleur() {
        solarSystem = new SolarSystem();
        simulator = new Simulator();
    }

    public List<Planet> getPlanets() {
        return solarSystem.getPlanets();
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


    public boolean hasOrbit(int index) {
        return solarSystem.getPlanets().get(index).hasOrbit();
    }

    public double getSemiMajorAxis(int index) {
        return solarSystem.getPlanets().get(index)
                .getOrbit().getSemiMajorAxis();
    }

    public double getSemiMinorAxis(int index) {
        return solarSystem.getPlanets().get(index)
                .getOrbit().getSemiMinorAxis();
    }

    public double getFocalOffset(int index) {
        return solarSystem.getPlanets().get(index)
                .getOrbit().getFocalOffset();
    }

    public void startSimulation() {
        simulator.start();
    }

    public void stopSimulation() {
        simulator.stop();
    }

    public void restartSimulation() {
        simulator.restart();
    }

    public void updateSimulation(double deltaTimeSeconds) {
        simulator.update(deltaTimeSeconds);
    }

    public void setAcceleration(int acceleration) {
        simulator.setAcceleration(acceleration);
    }

    public int getAcceleration() {
        return simulator.getAcceleration();
    }

    public double getElapsedDays() {
        return simulator.getElapsedDays();
    }

    public boolean isSimulationRunning() {
        return simulator.isRunning();
    }

    private Planet getPlanet(int index) {
        return solarSystem.getPlanets().get(index);
    }

    public Position getPlanetPosition(int index) {

        Planet planet = getPlanet(index);

        if (!planet.hasOrbit()) {
            return new Position(0.0, 0.0);
        }

        return planet.getOrbit()
                .getPosition(simulator.getElapsedDays());
    }
    public double getOrbitalPeriod(int index){
        return getPlanet(index).getOrbit().getOrbitalPeriod();
    }

    public double getOrbitalSpeed(int index) {
        return getPlanet(index).getOrbit().getOrbitalSpeed(simulator.getElapsedDays());
    }

    public double getDistanceBetweenSunAndPlanet(int index){
        return getPlanet(index).getOrbit().getPhysicalDistanceKm(simulator.getElapsedDays());
    }

    public double getOrbitCompletionPercentage(int index) {
        return getPlanet(index).getOrbit().getOrbitCompletionPercentage(simulator.getElapsedDays());
    }

    public int getNbCompletedOrbits(int index){
        return getPlanet(index).getOrbit().getCompletedOrbits(simulator.getElapsedDays());
    }
}
