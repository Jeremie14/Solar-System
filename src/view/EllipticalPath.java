package view;

import domain.Controleur;

import javax.swing.*;
import java.awt.*;
import java.awt.Graphics;

public class EllipticalPath extends JPanel{

    private Controleur controleur;

    public EllipticalPath(Controleur controleur){
        this.controleur = controleur;
        setOpaque(false);

    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;

        for (int i = 0; i < controleur.getNumberOfPlanets(); i++){

            g.setColor(Color.GRAY);

            int sizeX = (int) controleur.getRadiusX(i);
            int sizeY = (int) controleur.getRadiusY(i);

            int x = (int) controleur.getDistanceX(i);
            int y = (int) controleur.getDistanceY(i);

            g.drawOval(x, y, sizeX, sizeY);
        }
    }
}
