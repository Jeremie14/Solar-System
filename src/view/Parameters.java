package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.*;

import domain.Controleur;

public class Parameters extends JPanel {


    private static final Color PANEL_BACKGROUND =
            new Color(17, 24, 39);

    private static final Color FIELD_BACKGROUND =
            new Color(30, 41, 59);

    private static final Color BORDER_COLOR =
            new Color(51, 65, 85);

    private static final Color PRIMARY_TEXT =
            new Color(241, 245, 249);

    private static final Color SECONDARY_TEXT =
            new Color(148, 163, 184);

    private static final Color PRIMARY_BUTTON =
            new Color(37, 99, 235);

    private static final Color PRIMARY_HOVER =
            new Color(29, 78, 216);

    private static final Color SECONDARY_BUTTON =
            new Color(51, 65, 85);

    private static final Color SECONDARY_HOVER =
            new Color(71, 85, 105);


    private static final Font TITLE_FONT =
            new Font("SansSerif", Font.BOLD, 22);

    private static final Font SECTION_FONT =
            new Font("SansSerif", Font.BOLD, 15);

    private static final Font LABEL_FONT =
            new Font("SansSerif", Font.PLAIN, 12);

    private static final Font FIELD_FONT =
            new Font("SansSerif", Font.PLAIN, 13);

    private static final Font BUTTON_FONT =
            new Font("SansSerif", Font.BOLD, 12);

    private final JPanel content;

    private int currentRow = 0;

    private final Controleur controleur;

    private final JTextField areaTime;

    private final JTextField selectedPlanetText;
    private int selectedPlanetIndex = -1;

    private final JTextField distanceText;

    private final JTextField orbitalPeriodText;

    private final JTextField orbitalSpeedText;

    private final JTextField percentageText;

    private final JTextField nbOrbitsText;

    public Parameters(Controleur controleur) {
        this.controleur = controleur;
        setBackground(PANEL_BACKGROUND);
        setPreferredSize(new Dimension(260, 800));
        setMinimumSize(new Dimension(200, 0));
        setLayout(new BorderLayout());

        content = new ScrollableContent();

        content.setBackground(PANEL_BACKGROUND);
        content.setLayout(new GridBagLayout());
        content.setBorder(new EmptyBorder(16, 14, 16, 14));


        JLabel title = new JLabel("Solar System");
        title.setFont(TITLE_FONT);
        title.setForeground(PRIMARY_TEXT);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        addRow(title, 0, 12);
        addRow(createSeparator(), 0, 12);

        JLabel timerW = createLabel("Time passed: ");
        areaTime = createTextField();
        areaTime.setText("0 days");
        addIndicator(timerW, areaTime);

        JLabel speed = createLabel("Acceleration: ");
        Integer[] choices = {1, 2, 3, 4, 5, 10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        JComboBox<Integer> factor = createComboBox(choices);
        factor.setSelectedItem(controleur.getAcceleration());
        factor.addActionListener(e -> {
            Integer selected = (Integer) factor.getSelectedItem();
            if (selected != null) {
                controleur.setAcceleration(selected);
            }
        });
        addRow(speed, 0, 4);
        addRow(factor, 0, 12);

        JButton startButton = createButton(
                "Start",
                PRIMARY_BUTTON,
                PRIMARY_HOVER
        );
        startButton.addActionListener(e -> {
            controleur.startSimulation();
        });

        JButton stopButton = createButton(
                "Stop",
                SECONDARY_BUTTON,
                SECONDARY_HOVER
        );
        stopButton.addActionListener(e -> {
            controleur.stopSimulation();
        });

        JButton restartButton = createButton(
                "Restart",
                SECONDARY_BUTTON,
                SECONDARY_HOVER
        );
        restartButton.addActionListener(e -> {
            controleur.restartSimulation();
        });

        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 4, 0));

        buttonPanel.setOpaque(false);

        buttonPanel.add(startButton);
        buttonPanel.add(stopButton);
        buttonPanel.add(restartButton);

        addRow(buttonPanel, 0, 16);

        JRadioButton mercury = createRadioButton("Mercury");
        mercury.addActionListener(e -> selectPlanet(1));
        JRadioButton venus = createRadioButton("Venus");
        venus.addActionListener(e -> selectPlanet(2));
        JRadioButton earth = createRadioButton("Earth");
        earth.addActionListener(e -> selectPlanet(3));
        JRadioButton mars = createRadioButton("Mars");
        mars.addActionListener(e -> selectPlanet(4));
        JRadioButton jupiter = createRadioButton("Jupiter");
        jupiter.addActionListener(e -> selectPlanet(5));
        JRadioButton saturn = createRadioButton("Saturn");
        saturn.addActionListener(e -> selectPlanet(6));
        JRadioButton uranus = createRadioButton("Uranus");
        uranus.addActionListener(e -> selectPlanet(7));
        JRadioButton neptune = createRadioButton("Neptune");
        neptune.addActionListener(e -> selectPlanet(8));

        ButtonGroup group = new ButtonGroup();

        JPanel planetPanel = new JPanel(
                new GridLayout(4, 2, 4, 5)
        );

        planetPanel.setOpaque(false);

        JRadioButton[] planets = {
                mercury, venus, earth, mars, jupiter, saturn, uranus, neptune
        };

        for (JRadioButton planet : planets) {
            group.add(planet);
            planetPanel.add(planet);
        }
        addRow(planetPanel, 0, 14);
        addRow(createSeparator(), 0, 10);

        JLabel planetInformation = new JLabel("Planet information:");
        planetInformation.setFont(SECTION_FONT);
        planetInformation.setForeground(PRIMARY_TEXT);
        addRow(planetInformation, 0, 10);
        addRow(createSeparator(), 0, 10);

        JLabel selectedPlanet = createLabel("Selected planet: ");
        selectedPlanetText = createTextField();
        selectedPlanetText.setText("");
        addIndicator(selectedPlanet, selectedPlanetText);

        JLabel radius = createLabel("Radius: ");
        JTextField radiusText = createTextField();
        addIndicator(radius, radiusText);

        JLabel distance = createLabel("Distance from the sun: ");
        distanceText = createTextField();
        distanceText.setText("0");
        addIndicator(distance, distanceText);

        JLabel orbitalPeriod = createLabel("Orbital period: ");
        orbitalPeriodText = createTextField();
        addIndicator(orbitalPeriod, orbitalPeriodText);


        JLabel orbitalSpeed = createLabel("Orbital speed: ");
        orbitalSpeedText = createTextField();
        addIndicator(orbitalSpeed, orbitalSpeedText);

        JLabel percentage = createLabel("Orbit completion: ");
        percentageText = createTextField();
        addIndicator(percentage, percentageText);

        JLabel nbOrbits = createLabel("Number of orbits completed: ");
        nbOrbitsText = createTextField();
        addIndicator(nbOrbits, nbOrbitsText);
        addVerticalSpace();


        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.setBorder(null);
        scrollPane.setViewportBorder(null);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getViewport().setBackground(PANEL_BACKGROUND);
        JScrollBar verticalBar = scrollPane.getVerticalScrollBar();
        verticalBar.setUnitIncrement(16);
        verticalBar.setPreferredSize(new Dimension(8, 0));

        verticalBar.setUI(new BasicScrollBarUI() {

            @Override
            protected void configureScrollBarColors() {

                thumbColor = BORDER_COLOR;
                trackColor = PANEL_BACKGROUND;
            }

            @Override
            protected JButton createDecreaseButton(
                    int orientation) {

                return createEmptyButton();
            }

            @Override
            protected JButton createIncreaseButton(
                    int orientation) {

                return createEmptyButton();
            }
        });
        add(scrollPane, BorderLayout.CENTER);
    }


    private void addRow(Component component, int top, int bottom) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = currentRow++;
        gbc.weightx = 1.0;
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.insets = new Insets(top, 0, bottom, 0);
        content.add(component, gbc);
    }

    private void addIndicator(JLabel label, JTextField textField) {
        addRow(label, 0, 3);
        addRow(textField, 0, 8);
    }

    private void addVerticalSpace() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = currentRow++;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        JPanel spacer = new JPanel();
        spacer.setOpaque(false);
        content.add(spacer, gbc);
    }


    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(LABEL_FONT);
        label.setForeground(SECONDARY_TEXT);
        label.setHorizontalAlignment(SwingConstants.LEFT);

        return label;
    }


    private JTextField createTextField() {

        JTextField textField = new JTextField();

        textField.setEnabled(false);

        textField.setFont(FIELD_FONT);
        textField.setBackground(FIELD_BACKGROUND);
        textField.setForeground(PRIMARY_TEXT);
        textField.setDisabledTextColor(PRIMARY_TEXT);

        textField.setHorizontalAlignment(JTextField.CENTER);

        textField.setPreferredSize(new Dimension(100, 25));

        textField.setMinimumSize(new Dimension(0, 25));

        textField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                BORDER_COLOR
                        ),
                        new EmptyBorder(2, 6, 2, 6)
                )
        );

        return textField;
    }


    private JComboBox<Integer> createComboBox(Integer[] choices) {
        JComboBox<Integer> comboBox =
                new JComboBox<>(choices);

        comboBox.setUI(new BasicComboBoxUI() {

            @Override
            protected JButton createArrowButton() {

                JButton arrowButton = new JButton("\u25BE");

                arrowButton.setForeground(PRIMARY_TEXT);
                arrowButton.setBackground(FIELD_BACKGROUND);

                arrowButton.setBorderPainted(false);
                arrowButton.setFocusPainted(false);
                arrowButton.setOpaque(true);

                return arrowButton;
            }

            @Override
            public void paintCurrentValueBackground(Graphics g, Rectangle bounds, boolean hasFocus) {
                g.setColor(FIELD_BACKGROUND);
                g.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
            }

            @Override
            public void paintCurrentValue(Graphics g,
                                          Rectangle bounds, boolean hasFocus) {
                Graphics copy = g.create();
                try {
                    copy.clipRect(bounds.x, bounds.y, bounds.width, bounds.height);
                    copy.setFont(comboBox.getFont());
                    copy.setColor(PRIMARY_TEXT);
                    Object selected = comboBox.getSelectedItem();
                    if (selected != null) {
                        String text = selected.toString();
                        FontMetrics fm = copy.getFontMetrics();
                        int x = bounds.x + (bounds.width - fm.stringWidth(text)) / 2;
                        int y = bounds.y + (bounds.height - fm.getHeight()) / 2
                                + fm.getAscent();
                        copy.drawString(text, x, y);
                    }
                } finally {
                    copy.dispose();
                }
            }
        });

        comboBox.setFont(FIELD_FONT);
        comboBox.setBackground(FIELD_BACKGROUND);
        comboBox.setForeground(PRIMARY_TEXT);

        comboBox.setPreferredSize(new Dimension(100, 27));

        comboBox.setMinimumSize(new Dimension(0, 27));

        comboBox.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));

        comboBox.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        comboBox.setRenderer(new DefaultListCellRenderer() {

            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {

                JLabel label = (JLabel) super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus);
                label.setHorizontalAlignment(SwingConstants.CENTER);
                label.setForeground(PRIMARY_TEXT);
                label.setBackground(isSelected && index >= 0 ? PRIMARY_BUTTON : FIELD_BACKGROUND);
                label.setOpaque(true);
                return label;
            }
        });

        return comboBox;
    }


    private JButton createButton(String text, Color background, Color hoverColor) {
        JButton button = new JButton(text);
        button.setFont(BUTTON_FONT);
        button.setForeground(PRIMARY_TEXT);
        button.setBackground(background);

        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);

        button.setBorder(new EmptyBorder(5, 3, 5, 3));

        button.setPreferredSize(new Dimension(60, 30));

        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        button.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(hoverColor);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(background);
            }
        });
        return button;
    }


    private JRadioButton createRadioButton(String text) {
        JRadioButton radioButton = new JRadioButton(text);
        radioButton.setFont(LABEL_FONT);
        radioButton.setForeground(PRIMARY_TEXT);
        radioButton.setBackground(PANEL_BACKGROUND);
        radioButton.setOpaque(false);
        radioButton.setHorizontalAlignment(SwingConstants.LEFT);
        radioButton.setBorder(new EmptyBorder(0, 0, 0, 0));

        radioButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return radioButton;
    }


    private JSeparator createSeparator() {
        JSeparator separator = new JSeparator();
        separator.setForeground(BORDER_COLOR);
        separator.setBackground(BORDER_COLOR);
        separator.setPreferredSize(new Dimension(0, 2));

        return separator;
    }


    private JButton createEmptyButton() {

        JButton button = new JButton();

        Dimension zero = new Dimension(0, 0);

        button.setPreferredSize(zero);
        button.setMinimumSize(zero);
        button.setMaximumSize(zero);

        return button;
    }


    private static class ScrollableContent
            extends JPanel implements Scrollable {

        @Override
        public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }

        @Override
        public int getScrollableUnitIncrement(Rectangle visibleRect, int orientation, int direction) {
            return 16;
        }

        @Override
        public int getScrollableBlockIncrement(Rectangle visibleRect, int orientation, int direction) {
            return Math.max(16, visibleRect.height - 16);
        }

        @Override
        public boolean getScrollableTracksViewportWidth() {
            return true;
        }

        @Override
        public boolean getScrollableTracksViewportHeight() {
            return false;
        }
    }
    public void updateElapsedTime() {
        double elapsedDays = controleur.getElapsedDays();
        areaTime.setText((long) elapsedDays + " earth days");
    }

    private void selectPlanet(int index) {
        selectedPlanetIndex = index;
        selectedPlanetText.setText(controleur.getName(index));
        orbitalPeriodText.setText(controleur.getOrbitalPeriod(index) + " days");
        updatePlanetInformation();
    }
    public void updatePlanetInformation() {
        if (selectedPlanetIndex == -1) {
            return;
        }
        double orbitalSpeed = controleur.getOrbitalSpeed(selectedPlanetIndex);
        orbitalSpeedText.setText(String.format("%.2f km/s", orbitalSpeed));
        updatePlanetDistanceFromSun(selectedPlanetIndex);
        updatePlanetOrbitPercentage(selectedPlanetIndex);
        updatePlanetNbOrbits(selectedPlanetIndex);
    }
    public void updatePlanetDistanceFromSun(int index) {
        double distanceKm = controleur.getDistanceBetweenSunAndPlanet(index);
        distanceText.setText(String.format("%,.0f km", distanceKm));
    }

    private void updatePlanetOrbitPercentage(int index) {
        double percentage = controleur.getOrbitCompletionPercentage(index);
        percentageText.setText(String.format("%.2f%%", percentage));
    }

    private void updatePlanetNbOrbits(int index){
        int number = controleur.getNbCompletedOrbits(index);
        nbOrbitsText.setText(String.format("%,d", number));
    }
}
