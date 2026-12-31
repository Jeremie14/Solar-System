package view;

import domain.Controleur;
import domain.Planet;

import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Locale;

public class Parameters extends JPanel {

    private static final Color PANEL_BACKGROUND = new Color(11, 18, 32);
    private static final Color SECTION_BACKGROUND = new Color(17, 24, 39);
    private static final Color FIELD_BACKGROUND = new Color(30, 41, 59);
    private static final Color BORDER_COLOR = new Color(51, 65, 85);
    private static final Color PRIMARY_TEXT = new Color(241, 245, 249);
    private static final Color SECONDARY_TEXT = new Color(148, 163, 184);
    private static final Color SECTION_TEXT = new Color(147, 197, 253);
    private static final Color PRIMARY_BUTTON = new Color(37, 99, 235);
    private static final Color PRIMARY_HOVER = new Color(29, 78, 216);
    private static final Color SECONDARY_BUTTON = new Color(51, 65, 85);
    private static final Color SECONDARY_HOVER = new Color(71, 85, 105);
    private static final Color SELECTED_BACKGROUND = new Color(23, 44, 80);

    private static final Font TITLE_FONT = new Font("SansSerif", Font.BOLD, 22);
    private static final Font SECTION_FONT = new Font("SansSerif", Font.BOLD, 14);
    private static final Font PLANET_FONT = new Font("SansSerif", Font.BOLD, 24);
    private static final Font LABEL_FONT = new Font("SansSerif", Font.PLAIN, 12);
    private static final Font VALUE_FONT = new Font("SansSerif", Font.PLAIN, 12);
    private static final Font BUTTON_FONT = new Font("SansSerif", Font.BOLD, 12);
    private static final Font THUMBNAIL_FONT = new Font("SansSerif", Font.PLAIN, 11);

    private static final int PANEL_WIDTH = 370;
    private static final int MIN_PANEL_WIDTH = 340;
    private static final int PANEL_HEIGHT = 800;
    private static final int PANEL_PADDING = 12;
    private static final int SECTION_PADDING = 12;
    private static final int SECTION_GAP = 10;
    private static final int ROW_GAP = 7;
    private static final int CORNER_RADIUS = 12;
    private static final int THUMBNAIL_SIZE = 36;
    private static final int PLANET_IMAGE_SIZE = 85;
    private static final int PLANET_COLUMNS = 4;
    private static final int BUTTON_HEIGHT = 32;
    private static final int PROGRESS_HEIGHT = 10;
    private static final int PROGRESS_SCALE = 100;
    private static final int SCROLL_INCREMENT = 16;

    private static final Integer[] ACCELERATION_CHOICES = {1, 2, 3, 4, 5, 10, 20, 30, 40, 50, 60, 70, 80, 90, 100};

    private final Controleur controleur;
    private final Map<Planet, JToggleButton> planetButtons = new HashMap<>();

    private final JLabel elapsedTime = createValueLabel();
    private final JLabel planetName = createLabel("", PLANET_FONT, PRIMARY_TEXT);
    private final JLabel planetType = createLabel("", LABEL_FONT, SECONDARY_TEXT);
    private final JLabel planetRank = createLabel("", LABEL_FONT, SECONDARY_TEXT);
    private final JLabel planetImage = new JLabel();

    private final JLabel diameterText = createValueLabel();
    private final JLabel massText = createValueLabel();
    private final JLabel gravityText = createValueLabel();
    private final JLabel densityText = createValueLabel();
    private final JLabel orbitalPeriodText = createValueLabel();
    private final JLabel rotationPeriodText = createValueLabel();
    private final JLabel eccentricityText = createValueLabel();

    private final JLabel distanceText = createValueLabel();
    private final JLabel orbitalSpeedText = createValueLabel();
    private final JLabel nbOrbitsText = createValueLabel();
    private final JLabel percentageText = createValueLabel();

    private final JProgressBar orbitProgress = new JProgressBar(0, 100 * PROGRESS_SCALE);

    private final Runnable resetZoomAction;

    public Parameters(Controleur controleur, Runnable resetZoomAction) {
        this.controleur = controleur;
        this.resetZoomAction = resetZoomAction;

        setBackground(PANEL_BACKGROUND);
        setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        setMinimumSize(new Dimension(MIN_PANEL_WIDTH, 0));
        setLayout(new BorderLayout());

        JPanel content = new ScrollableContent();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(PANEL_BACKGROUND);
        content.setBorder(new EmptyBorder(PANEL_PADDING, PANEL_PADDING, PANEL_PADDING, PANEL_PADDING));

        JLabel title = createLabel("Solar System", TITLE_FONT, PRIMARY_TEXT);
        title.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel titlePanel = createTransparentPanel(new BorderLayout());
        titlePanel.add(title, BorderLayout.CENTER);

        content.add(titlePanel);
        content.add(Box.createVerticalStrut(SECTION_GAP));

        addSection(content, createSimulationSection());
        addSection(content, createPlanetSelectionSection());
        addSection(content, createCharacteristicsSection());
        addSection(content, createLiveDataSection());

        content.add(Box.createVerticalGlue());

        add(createScrollPane(content), BorderLayout.CENTER);

        updateElapsedTime();
        updateSelectedPlanet();
    }

    private JPanel createSimulationSection() {
        JPanel section = createSection("Simulation controls");

        JLabel modeLabel = createLabel("Simulation mode", LABEL_FONT, SECONDARY_TEXT);
        modeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        section.add(modeLabel);
        section.add(Box.createVerticalStrut(ROW_GAP));
        section.add(createSimulationModeSelector());
        section.add(Box.createVerticalStrut(SECTION_GAP));

        addIndicator(section, "Elapsed time", elapsedTime);

        JComboBox<Integer> acceleration = createAccelerationComboBox();
        acceleration.setSelectedItem(controleur.getAcceleration());

        acceleration.addActionListener(e -> {
            Integer selected = (Integer) acceleration.getSelectedItem();
            if (selected != null) {
                controleur.setAcceleration(selected);
            }
        });

        JPanel accelerationRow = createTransparentPanel(new BorderLayout(ROW_GAP, 0));
        accelerationRow.add(createLabel("Acceleration", LABEL_FONT, SECONDARY_TEXT), BorderLayout.WEST);
        accelerationRow.add(acceleration, BorderLayout.EAST);

        section.add(accelerationRow);
        section.add(Box.createVerticalStrut(SECTION_GAP));

        JButton startButton = createButton("Start", PRIMARY_BUTTON, PRIMARY_HOVER);
        JButton stopButton = createButton("Stop", SECONDARY_BUTTON, SECONDARY_HOVER);
        JButton restartButton = createButton("Restart", SECONDARY_BUTTON, SECONDARY_HOVER);
        JButton resetCameraButton = createButton("Reset Camera", SECONDARY_BUTTON, SECONDARY_HOVER);

        startButton.addActionListener(e -> controleur.startSimulation());
        stopButton.addActionListener(e -> controleur.stopSimulation());
        restartButton.addActionListener(e -> {
            controleur.restartSimulation();
            updateElapsedTime();
            updatePlanetInformation();
        });
        resetCameraButton.addActionListener(e -> resetZoomAction.run());

        JPanel buttons = createTransparentPanel(new GridLayout(1, 3, ROW_GAP, 0));
        buttons.add(startButton);
        buttons.add(stopButton);
        buttons.add(restartButton);

        JPanel cameraButtons = createTransparentPanel(new GridLayout(1, 1));
        cameraButtons.add(resetCameraButton);

        section.add(buttons);
        section.add(Box.createVerticalStrut(ROW_GAP));
        section.add(cameraButtons);

        return section;
    }

    private JPanel createSimulationModeSelector() {
        JPanel panel = new RoundedPanel(PANEL_BACKGROUND);
        panel.setLayout(new GridLayout(1, 2, 4, 0));
        panel.setBorder(new EmptyBorder(4, 4, 4, 4));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, BUTTON_HEIGHT + 8));

        JToggleButton standardButton = createModeButton("Standard");
        JToggleButton experimentalButton = createModeButton("Experimental");

        ButtonGroup modeGroup = new ButtonGroup();
        modeGroup.add(standardButton);
        modeGroup.add(experimentalButton);
        standardButton.setSelected(true);

        panel.add(standardButton);
        panel.add(experimentalButton);

        return panel;
    }

    private JToggleButton createModeButton(String text) {
        JToggleButton button = new JToggleButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (isSelected() || getModel().isRollover()) {
                    g2.setColor(isSelected() ? SECONDARY_BUTTON : FIELD_BACKGROUND);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), CORNER_RADIUS, CORNER_RADIUS);
                }
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                g2.setFont(getFont());
                g2.setColor(isSelected() || getModel().isRollover() ? PRIMARY_TEXT : SECONDARY_TEXT);
                FontMetrics metrics = g2.getFontMetrics();
                int x = (getWidth() - metrics.stringWidth(getText())) / 2;
                int y = (getHeight() - metrics.getHeight()) / 2 + metrics.getAscent();
                g2.drawString(getText(), x, y);
                if (hasFocus()) {
                    g2.fillRoundRect(x, y + 3, metrics.stringWidth(getText()), 2, 2, 2);
                }
                g2.dispose();
            }
        };

        button.setFont(BUTTON_FONT);
        button.setBorder(new EmptyBorder(0, 8, 0, 8));
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setRolloverEnabled(true);
        button.setPreferredSize(new Dimension(0, BUTTON_HEIGHT));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        return button;
    }

    private JPanel createPlanetSelectionSection() {
        JPanel section = createSection("Planet selection");

        JPanel header = createTransparentPanel(new BorderLayout(SECTION_GAP, 0));

        planetImage.setPreferredSize(new Dimension(PLANET_IMAGE_SIZE, PLANET_IMAGE_SIZE));
        planetImage.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel information = createTransparentPanel(new GridLayout(3, 1));
        information.add(planetName);
        information.add(planetType);
        information.add(planetRank);

        header.add(planetImage, BorderLayout.WEST);
        header.add(information, BorderLayout.CENTER);

        section.add(header);
        section.add(Box.createVerticalStrut(SECTION_GAP));

        JPanel selectionGrid = createTransparentPanel(new GridLayout(0, PLANET_COLUMNS, ROW_GAP, ROW_GAP));
        ButtonGroup group = new ButtonGroup();

        for (Planet planet : controleur.getSelectablePlanets()) {
            JToggleButton button = createPlanetButton(planet);
            button.addActionListener(e -> {
                controleur.selectPlanet(planet);
                updateSelectedPlanet();
            });

            planetButtons.put(planet, button);
            group.add(button);
            selectionGrid.add(button);
        }

        section.add(selectionGrid);

        return section;
    }

    private JPanel createCharacteristicsSection() {
        JPanel section = createSection("Planetary characteristics");

        addIndicator(section, "Mean diameter", diameterText);
        addIndicator(section, "Mass", massText);
        addIndicator(section, "Surface gravity", gravityText);
        addIndicator(section, "Mean density", densityText);
        addIndicator(section, "Orbital period", orbitalPeriodText);
        addIndicator(section, "Rotation period", rotationPeriodText);
        addIndicator(section, "Orbital eccentricity", eccentricityText);

        return section;
    }

    private JPanel createLiveDataSection() {
        JPanel section = createSection("Live simulation data");

        addIndicator(section, "Distance from Sun", distanceText);
        addIndicator(section, "Orbital speed", orbitalSpeedText);
        addIndicator(section, "Completed orbits", nbOrbitsText);
        addIndicator(section, "Orbit completion", percentageText);

        orbitProgress.setUI(new RoundedProgressBarUI());
        orbitProgress.setForeground(PRIMARY_BUTTON);
        orbitProgress.setBackground(BORDER_COLOR);
        orbitProgress.setBorderPainted(false);
        orbitProgress.setStringPainted(false);
        orbitProgress.setOpaque(false);
        orbitProgress.setPreferredSize(new Dimension(0, PROGRESS_HEIGHT));
        orbitProgress.setMaximumSize(new Dimension(Integer.MAX_VALUE, PROGRESS_HEIGHT));
        orbitProgress.setAlignmentX(Component.LEFT_ALIGNMENT);

        section.add(orbitProgress);

        return section;
    }

    private JPanel createSection(String title) {
        JPanel section = new RoundedPanel(SECTION_BACKGROUND);
        section.setLayout(new BoxLayout(section, BoxLayout.Y_AXIS));
        section.setAlignmentX(Component.LEFT_ALIGNMENT);

        section.setBorder(BorderFactory.createCompoundBorder(new RoundedBorder(BORDER_COLOR), new EmptyBorder(SECTION_PADDING, SECTION_PADDING, SECTION_PADDING, SECTION_PADDING)));

        JLabel sectionTitle = createLabel(title, SECTION_FONT, SECTION_TEXT);
        sectionTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        section.add(sectionTitle);
        section.add(Box.createVerticalStrut(SECTION_GAP));

        return section;
    }

    private void addSection(JPanel content, JPanel section) {
        section.setMaximumSize(new Dimension(Integer.MAX_VALUE, section.getPreferredSize().height));
        content.add(section);
        content.add(Box.createVerticalStrut(SECTION_GAP));
    }

    private void addIndicator(JPanel section, String title, JLabel value) {
        JPanel row = createTransparentPanel(new BorderLayout(ROW_GAP, 0));

        row.add(createLabel(title, LABEL_FONT, SECONDARY_TEXT), BorderLayout.WEST);
        row.add(value, BorderLayout.CENTER);

        section.add(row);
        section.add(Box.createVerticalStrut(ROW_GAP));
    }

    private JPanel createTransparentPanel(LayoutManager layout) {
        JPanel panel = new JPanel(layout);
        panel.setOpaque(false);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        return panel;
    }

    private static JLabel createLabel(String text, Font font, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        label.setForeground(color);
        return label;
    }

    private static JLabel createValueLabel() {
        JLabel label = createLabel("—", VALUE_FONT, PRIMARY_TEXT);
        label.setHorizontalAlignment(SwingConstants.RIGHT);
        return label;
    }

    private JButton createButton(String text, Color background, Color hoverColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? hoverColor : background);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), CORNER_RADIUS, CORNER_RADIUS);
                g2.dispose();
                super.paintComponent(g);
            }
        };

        button.setFont(BUTTON_FONT);
        button.setForeground(PRIMARY_TEXT);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setRolloverEnabled(true);
        button.setOpaque(false);
        button.setPreferredSize(new Dimension(0, BUTTON_HEIGHT));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        return button;
    }

    private JToggleButton createPlanetButton(Planet planet) {
        JToggleButton button = new JToggleButton(planet.getName(), PlanetImageRepository.getIcon(planet.getName(), THUMBNAIL_SIZE, THUMBNAIL_SIZE)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                Color background = isSelected() ? SELECTED_BACKGROUND : getModel().isRollover() ? SECONDARY_HOVER : FIELD_BACKGROUND;

                g2.setColor(background);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, CORNER_RADIUS, CORNER_RADIUS);

                g2.setColor(isSelected() ? PRIMARY_BUTTON : BORDER_COLOR);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, CORNER_RADIUS, CORNER_RADIUS);

                g2.dispose();
                super.paintComponent(g);
            }
        };

        button.setFont(THUMBNAIL_FONT);
        button.setForeground(PRIMARY_TEXT);
        button.setHorizontalTextPosition(SwingConstants.CENTER);
        button.setVerticalTextPosition(SwingConstants.BOTTOM);
        button.setHorizontalAlignment(SwingConstants.CENTER);
        button.setIconTextGap(4);
        button.setBorder(new EmptyBorder(5, 2, 5, 2));
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setRolloverEnabled(true);
        button.setOpaque(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        return button;
    }

    private JComboBox<Integer> createAccelerationComboBox() {
        JComboBox<Integer> comboBox = new JComboBox<>(ACCELERATION_CHOICES);

        comboBox.setFont(VALUE_FONT);
        comboBox.setForeground(PRIMARY_TEXT);
        comboBox.setBackground(FIELD_BACKGROUND);
        comboBox.setPreferredSize(new Dimension(95, 28));
        comboBox.setBorder(new RoundedBorder(BORDER_COLOR));
        comboBox.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        comboBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

                label.setText(value == null ? "" : value + "×");
                label.setHorizontalAlignment(SwingConstants.CENTER);
                label.setForeground(PRIMARY_TEXT);
                label.setBackground(isSelected && index >= 0 ? PRIMARY_BUTTON : FIELD_BACKGROUND);

                return label;
            }
        });

        comboBox.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton arrow = new JButton("▾");
                arrow.setForeground(PRIMARY_TEXT);
                arrow.setBackground(FIELD_BACKGROUND);
                arrow.setBorderPainted(false);
                arrow.setFocusPainted(false);
                return arrow;
            }

            @Override
            public void paintCurrentValueBackground(Graphics g, Rectangle bounds, boolean hasFocus) {
                g.setColor(FIELD_BACKGROUND);
                g.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
            }

            @Override
            public void paintCurrentValue(Graphics g, Rectangle bounds, boolean hasFocus) {
                Object selected = comboBox.getSelectedItem();

                if (selected == null) {
                    return;
                }

                Graphics copy = g.create();
                copy.clipRect(bounds.x, bounds.y, bounds.width, bounds.height);
                copy.setFont(comboBox.getFont());
                copy.setColor(PRIMARY_TEXT);

                String text = selected + "×";
                FontMetrics metrics = copy.getFontMetrics();

                int x = bounds.x + (bounds.width - metrics.stringWidth(text)) / 2;
                int y = bounds.y + (bounds.height - metrics.getHeight()) / 2 + metrics.getAscent();

                copy.drawString(text, x, y);
                copy.dispose();
            }
        });

        return comboBox;
    }

    private JScrollPane createScrollPane(JPanel content) {
        JScrollPane scrollPane = new JScrollPane(content);

        scrollPane.setBorder(null);
        scrollPane.setViewportBorder(null);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getViewport().setBackground(PANEL_BACKGROUND);

        JScrollBar verticalBar = scrollPane.getVerticalScrollBar();

        verticalBar.setUnitIncrement(SCROLL_INCREMENT);
        verticalBar.setPreferredSize(new Dimension(8, 0));

        verticalBar.setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                thumbColor = BORDER_COLOR;
                trackColor = PANEL_BACKGROUND;
            }

            @Override
            protected JButton createDecreaseButton(int orientation) {
                return createEmptyButton();
            }

            @Override
            protected JButton createIncreaseButton(int orientation) {
                return createEmptyButton();
            }
        });

        return scrollPane;
    }

    private JButton createEmptyButton() {
        JButton button = new JButton();
        Dimension zero = new Dimension(0, 0);

        button.setPreferredSize(zero);
        button.setMinimumSize(zero);
        button.setMaximumSize(zero);

        return button;
    }

    public void updateElapsedTime() {
        elapsedTime.setText(String.format(Locale.US, "%,d Earth days", (long) controleur.getElapsedDays()));
    }

    public void updateSelectedPlanet() {
        Planet planet = controleur.getSelectedPlanet();

        if (planet == null) {
            return;
        }

        planetName.setText(planet.getName());
        planetType.setText(planet.getType().getDisplayName());
        planetRank.setText("Planet " + controleur.getSelectedPlanetRank() + " from the Sun");
        planetImage.setIcon(PlanetImageRepository.getIcon(planet.getName(), PLANET_IMAGE_SIZE, PLANET_IMAGE_SIZE));

        planetButtons.forEach((body, button) -> button.setSelected(body == planet));

        updateStaticCharacteristics();
        updatePlanetInformation();
    }

    private void updateStaticCharacteristics() {
        diameterText.setText(String.format(Locale.US, "%,.0f km", controleur.getSelectedPlanetDiameter()));
        massText.setText(formatMass(controleur.getSelectedPlanetMass()));
        gravityText.setText(String.format(Locale.US, "%.2f m/s²", controleur.getSelectedPlanetGravity()));
        densityText.setText(String.format(Locale.US, "%.2f g/cm³", controleur.getSelectedPlanetDensity()));
        orbitalPeriodText.setText(String.format(Locale.US, "%,.2f days", controleur.getSelectedPlanetOrbitalPeriod()));
        eccentricityText.setText(String.format(Locale.US, "%.4f", controleur.getSelectedPlanetEccentricity()));

        double rotation = controleur.getSelectedPlanetRotationPeriod();
        rotationPeriodText.setText(String.format(Locale.US, "%,.2f h%s", Math.abs(rotation), rotation < 0 ? " (Retrograde)" : ""));
    }

    private String formatMass(double mass) {
        if (mass <= 0) {
            return "0 kg";
        }

        int exponent = (int) Math.floor(Math.log10(mass));
        double mantissa = mass / Math.pow(10, exponent);

        return String.format(Locale.US, "<html>%.3f × 10<sup>%d</sup> kg</html>", mantissa, exponent);
    }

    public void updatePlanetInformation() {
        if (controleur.getSelectedPlanet() == null) {
            return;
        }

        distanceText.setText(String.format(Locale.US, "%,.0f km", controleur.getSelectedPlanetDistance()));
        orbitalSpeedText.setText(String.format(Locale.US, "%.2f km/s", controleur.getSelectedPlanetOrbitalSpeed()));
        nbOrbitsText.setText(String.format(Locale.US, "%,d", controleur.getSelectedPlanetCompletedOrbits()));

        double percentage = controleur.getSelectedPlanetOrbitCompletion();

        percentageText.setText(String.format(Locale.US, "%.2f%%", percentage));
        orbitProgress.setValue((int) Math.round(percentage * PROGRESS_SCALE));
    }

    private static class RoundedPanel extends JPanel {

        private final Color background;

        public RoundedPanel(Color background) {
            this.background = background;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(background);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, CORNER_RADIUS, CORNER_RADIUS);
            g2.dispose();
        }
    }

    private static class RoundedBorder extends AbstractBorder {

        private final Color color;

        public RoundedBorder(Color color) {
            this.color = color;
        }

        @Override
        public void paintBorder(Component component, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.drawRoundRect(x, y, width - 1, height - 1, CORNER_RADIUS, CORNER_RADIUS);
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component component) {
            return new Insets(1, 1, 1, 1);
        }

        @Override
        public Insets getBorderInsets(Component component, Insets insets) {
            insets.set(1, 1, 1, 1);
            return insets;
        }
    }

    private static class RoundedProgressBarUI extends javax.swing.plaf.basic.BasicProgressBarUI {

        @Override
        protected void paintDeterminate(Graphics g, JComponent component) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int width = component.getWidth();
            int height = component.getHeight();
            int filledWidth = (int) Math.round(width * progressBar.getPercentComplete());

            g2.setColor(progressBar.getBackground());
            g2.fillRoundRect(0, 0, width, height, height, height);

            g2.setColor(progressBar.getForeground());
            g2.fillRoundRect(0, 0, filledWidth, height, height, height);

            g2.dispose();
        }
    }

    private static class ScrollableContent extends JPanel implements Scrollable {

        @Override
        public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }

        @Override
        public int getScrollableUnitIncrement(Rectangle visibleRect, int orientation, int direction) {
            return SCROLL_INCREMENT;
        }

        @Override
        public int getScrollableBlockIncrement(Rectangle visibleRect, int orientation, int direction) {
            return Math.max(SCROLL_INCREMENT, visibleRect.height - SCROLL_INCREMENT);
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
}
