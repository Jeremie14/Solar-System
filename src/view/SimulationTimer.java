package view;

import domain.Controleur;
import javax.swing.Timer;

public class SimulationTimer {

    private static final int INTERVAL_MS = 16;

    private final Controleur controleur;
    private final SystemDisplay systemDisplay;
    private final Timer timer;
    private final Parameters parameters;

    private long lastUpdateTime;

    public SimulationTimer(
            Controleur controleur,
            SystemDisplay systemDisplay,
            Parameters parameters) {

        this.controleur = controleur;
        this.systemDisplay = systemDisplay;
        this.parameters = parameters;

        timer = new Timer(INTERVAL_MS, e -> tick());
    }

    public void start() {
        if (!timer.isRunning()) {
            lastUpdateTime = System.nanoTime();
            timer.start();
        }
    }

    public void stop() {
        timer.stop();
    }

    private void tick() {
        long currentTime = System.nanoTime();
        double deltaTimeSeconds = (currentTime - lastUpdateTime) / 1_000_000_000.0;
        lastUpdateTime = currentTime;
        controleur.updateSimulation(deltaTimeSeconds);
        systemDisplay.repaint();
        parameters.updateElapsedTime();
        controleur.updateSimulation(deltaTimeSeconds);
        systemDisplay.repaint();
        parameters.updateElapsedTime();
        parameters.updatePlanetInformation();
    }
}
