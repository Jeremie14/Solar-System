package domain;

import java.util.Timer;

public class Simulator {

    private double elapsedDays = 0.0;
    private int acceleration = 1;
    private boolean running = false;

    Timer timer = new Timer();
    public Simulator(){}

    public Timer timerSimulation(){
        return timer;
    }

    public void start(){
        running = true;
    }

    public void stop(){
        running = false;
    }

    public void restart(){
        elapsedDays = 0.0;
        running = false;
    }

    public void update(double deltaTimeSeconds) {

        if (running) {
            elapsedDays += deltaTimeSeconds * acceleration;
        }
    }

    public void setAcceleration(int acceleration) {

        if (acceleration < 1 || acceleration > 5) {
            throw new IllegalArgumentException(
                    "Acceleration must be between 1 and 5"
            );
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
}
