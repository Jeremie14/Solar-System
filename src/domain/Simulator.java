package domain;

import domain.engine.SimulationEngine;

public class Simulator {

    private static final int MIN_ACCELERATION = 1;
    private static final int MAX_ACCELERATION = 100;

    private double elapsedDays;
    private int acceleration;
    private boolean running;

    private SimulationEngine simulationEngine;

    public Simulator() {
        this.elapsedDays = 0.0;
        this.acceleration = MIN_ACCELERATION;
        this.running = false;
    }

    public void start() {
        running = true;
    }

    public void stop() {
        running = false;
    }

    public void restart() {
        elapsedDays = 0.0;
        running = false;
    }

    public void update(double deltaTimeSeconds) {
        if (!Double.isFinite(deltaTimeSeconds) || deltaTimeSeconds < 0.0) {
            throw new IllegalArgumentException("Delta time must be non-negative and finite");
        }

        if (!running) {
            return;
        }

        double additionalDays = deltaTimeSeconds * acceleration;

        if (!Double.isFinite(additionalDays)) {
            throw new ArithmeticException("Overflow during time multiplication");
        }

        double newElapsedDays = elapsedDays + additionalDays;

        if (!Double.isFinite(newElapsedDays)) {
            throw new ArithmeticException("Overflow during time accumulation");
        }

        elapsedDays = newElapsedDays;
    }

    public void setAcceleration(int acceleration) {
        if (acceleration < MIN_ACCELERATION || acceleration > MAX_ACCELERATION) {
            throw new IllegalArgumentException("Acceleration must be between " + MIN_ACCELERATION + " and " + MAX_ACCELERATION);
        }

        this.acceleration = acceleration;
    }

    public double getElapsedDays() {
        return elapsedDays;
    }

    public int getAcceleration() {
        return acceleration;
    }

    public boolean isRunning() {
        return running;
    }

    public void setSimulationMode(SimulationMode mode){

    }
}
