package domain;

import java.awt.Color;
import java.util.List;
import java.util.Comparator;

public class Controleur {

    private final SolarSystem solarSystem;
    private final Simulator simulator;
    private Planet selectedPlanet;

    public Controleur() {
        solarSystem = new SolarSystem();
        simulator = new Simulator();
        selectedPlanet = getSelectablePlanets().stream().findFirst().orElse(null);
    }

    public List<Planet> getPlanets() {
        return solarSystem.getPlanets();
    }

    public List<Planet> getSelectablePlanets() {
        return getPlanets().stream()
                .filter(Planet::hasOrbit)
                .sorted(Comparator.comparingDouble(planet -> planet.getOrbit().getSemiMajorAxis()))
                .toList();
    }

    private Planet getPlanet(int index) {
        return solarSystem.getPlanets().get(index);
    }

    public void selectPlanet(Planet planet) {
        if (!getSelectablePlanets().contains(planet)) {
            throw new IllegalArgumentException("Invalid planet selection");
        }
        selectedPlanet = planet;
    }

    public Planet getSelectedPlanet() {
        return selectedPlanet;
    }

    public int getSelectedPlanetRank() {
        return getSelectablePlanets().indexOf(selectedPlanet) + 1;
    }

    public double getRadiusX(int index) {
        return getPlanet(index).getRadiusX();
    }

    public double getRadiusY(int index) {
        return getPlanet(index).getRadiusY();
    }

    public Color getColor(int index) {
        return getPlanet(index).getColor();
    }

    public int getNumberOfPlanets() {
        return solarSystem.getPlanets().size();
    }

    public String getName(int index) {
        return getPlanet(index).getName();
    }

    public boolean hasOrbit(int index) {
        return getPlanet(index).hasOrbit();
    }

    public double getSemiMajorAxis(int index) {
        return getPlanet(index).getOrbit().getSemiMajorAxis();
    }

    public double getSemiMinorAxis(int index) {
        return getPlanet(index).getOrbit().getSemiMinorAxis();
    }

    public double getFocalOffset(int index) {
        return getPlanet(index).getOrbit().getFocalOffset();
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

    public Position getPlanetPosition(int index) {
        Planet planet = getPlanet(index);
        if (!planet.hasOrbit()) {
            return new Position(0.0, 0.0);
        }
        return planet.getOrbit().getPosition(simulator.getElapsedDays());
    }

    public double getOrbitalPeriod(int index) {
        return getPlanet(index).getOrbit().getOrbitalPeriod();
    }

    public double getOrbitalSpeed(int index) {
        return getPlanet(index).getOrbit().getOrbitalSpeed(simulator.getElapsedDays());
    }

    public double getDistanceBetweenSunAndPlanet(int index) {
        return getPlanet(index).getOrbit().getPhysicalDistanceKm(simulator.getElapsedDays());
    }

    public double getOrbitCompletionPercentage(int index) {
        return getPlanet(index).getOrbit().getOrbitCompletionPercentage(simulator.getElapsedDays());
    }

    public int getNbCompletedOrbits(int index) {
        return getPlanet(index).getOrbit().getCompletedOrbits(simulator.getElapsedDays());
    }

    public double getSelectedPlanetDiameter() {
        return selectedPlanet.getMeanDiameterKm();
    }

    public double getSelectedPlanetMass() {
        return selectedPlanet.getMassKg();
    }

    public double getSelectedPlanetGravity() {
        return selectedPlanet.getSurfaceGravity();
    }

    public double getSelectedPlanetDensity() {
        return selectedPlanet.getMeanDensity();
    }

    public double getSelectedPlanetRotationPeriod() {
        return selectedPlanet.getRotationPeriodHours();
    }

    public double getSelectedPlanetOrbitalPeriod() {
        return selectedPlanet.getOrbit().getOrbitalPeriod();
    }

    public double getSelectedPlanetEccentricity() {
        return selectedPlanet.getOrbit().getEccentricity();
    }

    public double getSelectedPlanetDistance() {
        return selectedPlanet.getOrbit().getPhysicalDistanceKm(getElapsedDays());
    }

    public double getSelectedPlanetOrbitalSpeed() {
        return selectedPlanet.getOrbit().getOrbitalSpeed(getElapsedDays());
    }

    public double getSelectedPlanetOrbitCompletion() {
        return selectedPlanet.getOrbit().getOrbitCompletionPercentage(getElapsedDays());
    }

    public int getSelectedPlanetCompletedOrbits() {
        return selectedPlanet.getOrbit().getCompletedOrbits(getElapsedDays());
    }
}
