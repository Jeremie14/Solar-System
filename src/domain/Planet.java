package domain;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Planet {

    private String name;
    private double radiusInX;
    private double radiusInY;
    private double orbitalSpeed;
    private double revolutionaryTime;
    private double distanceFromSun;
    private Color color;

    public Planet(String name, double radiusInX, double radiusInY, double orbitalSpeed,
                  double revolutionaryTime, double distanceFromSun, Color color )
    {
        this.name = name;
        this.radiusInX = radiusInX;
        this.radiusInY = radiusInY;
        this.orbitalSpeed = orbitalSpeed;
        this.revolutionaryTime = revolutionaryTime;
        this.distanceFromSun = distanceFromSun;
        this.color = color;
    }

    public String getName(){
        return name;
    }

    public double getRadiusX(){
        return radiusInX;
    }

    public double getRadiusY(){
        return radiusInY;
    }

    public double getOrbitalSpeed(){
        return orbitalSpeed;
    }

    public double getRevolutionaryTime(){
        return revolutionaryTime;
    }

    public double getDistanceFromSun(){
        return distanceFromSun;
    }

    public Color getColor(){
        return color;
    }

}
