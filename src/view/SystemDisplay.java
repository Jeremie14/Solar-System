package view;

import domain.Controleur;
import domain.Planet;

import java.awt.Graphics;

public class SystemDisplay {

    private Controleur controleur;

    public SystemDisplay(Controleur controleur){
        this.controleur = controleur;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (Planet planet : Controleur.getPlanets()) {

            g.setColor(planet.getColor());

            int x = (int) planet.getX();
            int y = (int) planet.getY();
            int size = (int) planet.getRadius();

            g.fillOval(x, y, size, size);
        }
    }
}
