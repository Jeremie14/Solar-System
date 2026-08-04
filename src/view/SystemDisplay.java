package view;

import domain.Controleur;
import domain.Planet;

import javax.swing.*;
import java.awt.*;
import java.awt.Graphics;

public class SystemDisplay extends JPanel {

    private Controleur controleur;

    public SystemDisplay(Controleur controleur){
        this.controleur = controleur;
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;

        for (int i = 0; i < controleur.getNumberOfPlanets(); i++) {

            g.setColor(controleur.getColor(i));

            int sizeX = (int) controleur.getRadiusX(i);
            int sizeY = (int) controleur.getRadiusY(i);

            int x;
            int y;

            if ("Sun".equals(controleur.getName(i))) {
                x = centerX - sizeX / 2;
                y = centerY - sizeY / 2;
            }

            else {
                x = centerX + (int) controleur.getDistanceX(i) - sizeX / 2;
                y = centerY - sizeY / 2;
                //y = centerY + (int) controleur.getDistanceY(i) - sizeY / 2;
            }

            g.fillOval(x, y, sizeX, sizeY);
        }
    }
}
