package domain;

//import javax.swing.Timer;

public class Simulator {

    private double elapsedDays = 0.0;
    private int acceleration = 1;
    private boolean running = false;

    private static final int MIN_ACCELERATION = 1;
    private static final int MAX_ACCELERATION = 100;

    public Simulator(){}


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

        if (acceleration < MIN_ACCELERATION || acceleration > MAX_ACCELERATION) {
            throw new IllegalArgumentException("Acceleration must be between "
                            + MIN_ACCELERATION + " and " + MAX_ACCELERATION);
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
