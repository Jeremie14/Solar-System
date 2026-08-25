package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import static java.io.File.separator;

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

        JSeparator separator1 = new JSeparator();
        separator1.setPreferredSize(new Dimension(200, 2));
        separator1.setBackground(Color.BLACK);
        add(separator1);

        JLabel timerW = new JLabel("Time passed: ");
        timerW.setAlignmentX(Component.RIGHT_ALIGNMENT);
        add(timerW);

        JTextField areaTime = new JTextField();
        areaTime.setEnabled(false);
        areaTime.setHorizontalAlignment(JTextField.CENTER);
        areaTime.setPreferredSize(new Dimension(160, 20));
        areaTime.setMaximumSize(new Dimension(120, 20));
        areaTime.setAlignmentX(Component.CENTER_ALIGNMENT);
        areaTime.addActionListener(e->{});
        add(areaTime);

        JLabel speed = new JLabel("Acceleration: ");
        speed.setAlignmentX(Component.RIGHT_ALIGNMENT);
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
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        JButton stopButton = new JButton("Stop");
        stopButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        JButton restartButton = new JButton("Restart");
        restartButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        add(startButton);
        add(stopButton);
        add(restartButton);

        /*JPanel buttonPanel = new JPanel();
        buttonPanel.add(startButton);
        buttonPanel.add(stopButton);
        buttonPanel.add(restartButton);
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonPanel.setPreferredSize(new Dimension(40, 10));
        add(buttonPanel);*/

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
            rb.setAlignmentX(Component.CENTER_ALIGNMENT);
            add(rb);
        }

        JSeparator separator2 = new JSeparator();
        separator2.setPreferredSize(new Dimension(200, 2));
        separator2.setBackground(Color.BLACK);
        add(separator2);

        JLabel planetInformation = new JLabel("Planet information:");
        planetInformation.setAlignmentX(Component.CENTER_ALIGNMENT);
        planetInformation.setFont(new Font("Arial", Font.BOLD, 14));
        add(planetInformation);

        JSeparator separator3 = new JSeparator();
        separator3.setPreferredSize(new Dimension(200, 2));
        separator3.setBackground(Color.BLACK);
        add(separator3);

        JLabel selectedPlanet = new JLabel("Selected planet: ");
        selectedPlanet.setAlignmentX(Component.RIGHT_ALIGNMENT);
        add(selectedPlanet);
        JTextField selectedPlanetText = new JTextField();
        selectedPlanetText.setEnabled(false);
        selectedPlanetText.setHorizontalAlignment(JTextField.CENTER);
        selectedPlanetText.setPreferredSize(new Dimension(60, 20));
        selectedPlanetText.setMaximumSize(new Dimension(60, 20));
        selectedPlanetText.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(selectedPlanetText);

        JLabel radius = new JLabel("Radius: ");
        radius.setAlignmentX(Component.RIGHT_ALIGNMENT);
        add(radius);
        JTextField radiusText = new JTextField();
        radiusText.setEnabled(false);
        radiusText.setHorizontalAlignment(JTextField.CENTER);
        radiusText.setPreferredSize(new Dimension(60, 20));
        radiusText.setMaximumSize(new Dimension(60, 20));
        radiusText.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(radiusText);

        JLabel distance = new JLabel("Distance from the sun: ");
        distance.setAlignmentX(Component.RIGHT_ALIGNMENT);
        add(distance);
        JTextField distanceText = new JTextField();
        distanceText.setEnabled(false);
        distanceText.setHorizontalAlignment(JTextField.CENTER);
        distanceText.setPreferredSize(new Dimension(60, 20));
        distanceText.setMaximumSize(new Dimension(60, 20));
        distanceText.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(distanceText);

        JLabel orbitalPeriod = new JLabel("Orbital period: ");
        orbitalPeriod.setAlignmentX(Component.RIGHT_ALIGNMENT);
        add(orbitalPeriod);
        JTextField orbitalPeriodText = new JTextField();
        orbitalPeriodText.setEnabled(false);
        orbitalPeriodText.setHorizontalAlignment(JTextField.CENTER);
        orbitalPeriodText.setPreferredSize(new Dimension(60, 20));
        orbitalPeriodText.setMaximumSize(new Dimension(60, 20));
        orbitalPeriodText.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(orbitalPeriodText);

        JLabel orbitalSpeed = new JLabel("Orbital speed: ");
        orbitalSpeed.setAlignmentX(Component.RIGHT_ALIGNMENT);
        add(orbitalSpeed);
        JTextField orbitalSpeedText = new JTextField();
        orbitalSpeedText.setEnabled(false);
        orbitalSpeedText.setHorizontalAlignment(JTextField.CENTER);
        orbitalSpeedText.setPreferredSize(new Dimension(60, 20));
        orbitalSpeedText.setMaximumSize(new Dimension(60, 20));
        orbitalSpeedText.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(orbitalSpeedText);

        JLabel percentage = new JLabel("Orbit completed at: ");
        percentage.setAlignmentX(Component.RIGHT_ALIGNMENT);
        add(percentage);
        JTextField percentageText = new JTextField();
        percentageText.setEnabled(false);
        percentageText.setHorizontalAlignment(JTextField.CENTER);
        percentageText.setPreferredSize(new Dimension(60, 20));
        percentageText.setMaximumSize(new Dimension(60, 20));
        percentageText.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(percentageText);

        JLabel nbOrbits = new JLabel("Nb orbits completed: ");
        nbOrbits.setAlignmentX(Component.RIGHT_ALIGNMENT);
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
