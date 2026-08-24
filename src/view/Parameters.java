package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Parameters extends JPanel{

    private int startX;
    private int startY;

    public Parameters() {

        setBackground(new Color(160, 160, 160));
        setPreferredSize(new Dimension(200, 200));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Solar System");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(title);

        JLabel timerW = new JLabel("Time passed: ");
        timerW.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(timerW);

        JTextField areaTime = new JTextField();
        areaTime.setEnabled(false);
        areaTime.setHorizontalAlignment(JTextField.CENTER);
        areaTime.setPreferredSize(new Dimension(60, 20));
        areaTime.setMaximumSize(new Dimension(60, 20));
        areaTime.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(areaTime);

        JLabel speed = new JLabel("Acceleration: ");
        speed.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(speed);

        Integer[] choices = {1, 2, 3, 4, 5};
        JComboBox<Integer> factor = new JComboBox<>(choices);
        factor.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Integer selected = (Integer) factor.getSelectedItem();
            }
        });
        factor.setPreferredSize(new Dimension(60, 20));
        factor.setMaximumSize(new Dimension(60, 20));
        factor.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(factor);

        JButton startButton = new JButton("Start");
        JButton stopButton = new JButton("Stop");
        JButton restartButton = new JButton("Restart");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(startButton);
        buttonPanel.add(stopButton);
        buttonPanel.add(restartButton);
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonPanel.setPreferredSize(new Dimension(40, 10));
        add(buttonPanel);

        JRadioButton mercury = new JRadioButton("Mercury");
        JRadioButton venus = new JRadioButton("Venus");
        JRadioButton earth = new JRadioButton("Earth");
        JRadioButton mars = new JRadioButton("Mars");
        JRadioButton jupiter = new JRadioButton("Jupiter");
        JRadioButton saturn = new JRadioButton("Saturn");
        JRadioButton uranus = new JRadioButton("Uranus");
        JRadioButton neptune = new JRadioButton("Neptune");

        ButtonGroup group = new ButtonGroup();
        group.add(mercury);
        group.add(venus);
        group.add(earth);
        group.add(mars);
        group.add(jupiter);
        group.add(saturn);
        group.add(uranus);
        group.add(neptune);

        for (JRadioButton rb : new JRadioButton[]{mercury, venus, earth, mars, jupiter, saturn, uranus, neptune}) {
            if (rb == mercury){
                rb.setAlignmentX(Component.LEFT_ALIGNMENT);
            }
            rb.setAlignmentX(Component.CENTER_ALIGNMENT);
            add(rb);
        }

        JLabel planetInformation = new JLabel("Planet information:");
        planetInformation.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(planetInformation);

        JLabel selectedPlanet = new JLabel("Selected planet: ");
        selectedPlanet.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(selectedPlanet);
        JTextField selectedPlanetText = new JTextField();
        selectedPlanetText.setEnabled(false);
        selectedPlanetText.setHorizontalAlignment(JTextField.CENTER);
        selectedPlanetText.setPreferredSize(new Dimension(60, 20));
        selectedPlanetText.setMaximumSize(new Dimension(60, 20));
        selectedPlanetText.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(selectedPlanetText);

        JLabel radius = new JLabel("Radius: ");
        radius.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(radius);
        JTextField radiusText = new JTextField();
        radiusText.setEnabled(false);
        radiusText.setHorizontalAlignment(JTextField.CENTER);
        radiusText.setPreferredSize(new Dimension(60, 20));
        radiusText.setMaximumSize(new Dimension(60, 20));
        radiusText.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(radiusText);

        JLabel distance = new JLabel("Distance from the sun: ");
        distance.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(distance);
        JTextField distanceText = new JTextField();
        distanceText.setEnabled(false);
        distanceText.setHorizontalAlignment(JTextField.CENTER);
        distanceText.setPreferredSize(new Dimension(60, 20));
        distanceText.setMaximumSize(new Dimension(60, 20));
        distanceText.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(distanceText);

        JLabel orbitalPeriod = new JLabel("Orbital period: ");
        orbitalPeriod.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(orbitalPeriod);
        JTextField orbitalPeriodText = new JTextField();
        orbitalPeriodText.setEnabled(false);
        orbitalPeriodText.setHorizontalAlignment(JTextField.CENTER);
        orbitalPeriodText.setPreferredSize(new Dimension(60, 20));
        orbitalPeriodText.setMaximumSize(new Dimension(60, 20));
        orbitalPeriodText.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(orbitalPeriodText);

        JLabel orbitalSpeed = new JLabel("Orbital speed: ");
        orbitalSpeed.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(orbitalSpeed);
        JTextField orbitalSpeedText = new JTextField();
        orbitalSpeedText.setEnabled(false);
        orbitalSpeedText.setHorizontalAlignment(JTextField.CENTER);
        orbitalSpeedText.setPreferredSize(new Dimension(60, 20));
        orbitalSpeedText.setMaximumSize(new Dimension(60, 20));
        orbitalSpeedText.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(orbitalSpeedText);

        JLabel nbOrbits = new JLabel("Nb orbits completed: ");
        nbOrbits.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(nbOrbits);
        JTextField nbOrbitsText = new JTextField();
        nbOrbitsText.setEnabled(false);
        nbOrbitsText.setHorizontalAlignment(JTextField.CENTER);
        nbOrbitsText.setPreferredSize(new Dimension(60, 20));
        nbOrbitsText.setMaximumSize(new Dimension(60, 20));
        nbOrbitsText.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(nbOrbitsText);

    }




}
