package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Parameters extends JPanel{

    private int startX;
    private int startY;

    public Parameters() {

        //setForeground(new Color(160, 160, 160));
        setBackground(new Color(160, 160, 160));
        setPreferredSize(new Dimension(200, 200));

        //setLayout(new BorderLayout());

        JLabel title = new JLabel("Solar System");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        add(title);

        JLabel timerW = new JLabel("Time passed: ");
        add(timerW);

        JTextField areaTime = new JTextField();
        areaTime.setEnabled(false);
        areaTime.setPreferredSize(new Dimension(60, 20));
        add(areaTime);

        JLabel speed = new JLabel("Acceleration: ");
        add(speed);

        Integer[] choices = {1, 2, 3, 4, 5};
        JComboBox<Integer> factor = new JComboBox<>(choices);
        factor.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Integer selected = (Integer) factor.getSelectedItem();
                System.out.println("Selected: " + selected);
            }
        });
        factor.setPreferredSize(new Dimension(60, 20));
        add(factor);

        JButton startButton = new JButton("Start");
        add(startButton);

        JButton stopButton = new JButton("Stop");
        add(stopButton);

        JButton restartButton = new JButton("Restart");
        add(restartButton);

        /*JLabel daysPassed = new JLabel("Days passed: ");
        add(daysPassed);

        JLabel numberOrbits = new JLabel("Number of orbits: ");
        add(numberOrbits);

        JLabel daysMercury = new JLabel("Mercury: ");
        add(daysMercury);

        JLabel daysVenus = new JLabel("Venus: ");
        add(daysVenus);

        JLabel daysEarth = new JLabel("Earth: ");
        add(daysEarth);

        JLabel daysMars = new JLabel("Mars: ");
        add(daysMars);

        JLabel daysJupiter = new JLabel("Jupiter: ");
        add(daysJupiter);

        JLabel daysSaturne = new JLabel("Saturne: ");
        add(daysSaturne);

        JLabel daysUranus = new JLabel("Uranus: ");
        add(daysUranus);*/
    }




}
