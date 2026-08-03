package view;

import domain.Controleur;
import domain.Planet;

import javax.swing.*;
import java.awt.Graphics;

public class SystemDisplay extends JPanel {

    private Controleur controleur;

    public SystemDisplay(Controleur controleur){
        this.controleur = controleur;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (int i = 0; i < controleur.getNumberOfPlanets(); i++) {

            g.setColor(controleur.getColor(i));

            int x = (int) controleur.getDistanceX(i);
            int y = (int) controleur.getDistanceY(i);

            int sizeX = (int) controleur.getRadiusX(i);
            int sizeY = (int) controleur.getRadiusY(i);

            g.fillOval(x, y, sizeX, sizeY);
        }
    }
}
