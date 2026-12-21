package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.*;
import java.awt.event.*;

public class Parameters extends JPanel {

    // ==============================
    // COLOR PALETTE
    // ==============================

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

    // ==============================
    // TYPOGRAPHY
    // ==============================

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

    public Parameters() {

        setBackground(PANEL_BACKGROUND);
        setPreferredSize(new Dimension(260, 800));
        setMinimumSize(new Dimension(200, 0));
        setLayout(new BorderLayout());

        content = new ScrollableContent();

        content.setBackground(PANEL_BACKGROUND);
        content.setLayout(new GridBagLayout());

        content.setBorder(
                new EmptyBorder(16, 14, 16, 14)
        );

        // ==============================
        // TITLE
        // ==============================

        JLabel title = new JLabel("Solar System");

        title.setFont(TITLE_FONT);
        title.setForeground(PRIMARY_TEXT);
        title.setHorizontalAlignment(SwingConstants.CENTER);

        addRow(title, 0, 12);

        // First separator
        addRow(createSeparator(), 0, 12);

        // ==============================
        // TIME PASSED
        // ==============================

        JLabel timerW = createLabel("Time passed: ");

        JTextField areaTime = createTextField();

        areaTime.addActionListener(e -> {});

        addIndicator(timerW, areaTime);

        // ==============================
        // ACCELERATION
        // ==============================

        JLabel speed = createLabel("Acceleration: ");

        Integer[] choices = {1, 2, 3, 4, 5};

        JComboBox<Integer> factor = createComboBox(choices);

        factor.addActionListener(e -> {

            Integer selected =
                    (Integer) factor.getSelectedItem();
        });

        addRow(speed, 0, 4);
        addRow(factor, 0, 12);

        // ==============================
        // SIMULATION BUTTONS
        // ==============================

        JButton startButton = createButton(
                "Start",
                PRIMARY_BUTTON,
                PRIMARY_HOVER
        );

        JButton stopButton = createButton(
                "Stop",
                SECONDARY_BUTTON,
                SECONDARY_HOVER
        );

        JButton restartButton = createButton(
                "Restart",
                SECONDARY_BUTTON,
                SECONDARY_HOVER
        );

        JPanel buttonPanel = new JPanel(
                new GridLayout(1, 3, 4, 0)
        );

        buttonPanel.setOpaque(false);

        buttonPanel.add(startButton);
        buttonPanel.add(stopButton);
        buttonPanel.add(restartButton);

        addRow(buttonPanel, 0, 16);

        // ==============================
        // PLANET SELECTION
        // ==============================

        JRadioButton mercury = createRadioButton("Mercury");
        JRadioButton venus = createRadioButton("Venus");
        JRadioButton earth = createRadioButton("Earth");
        JRadioButton mars = createRadioButton("Mars");
        JRadioButton jupiter = createRadioButton("Jupiter");
        JRadioButton saturn = createRadioButton("Saturn");
        JRadioButton uranus = createRadioButton("Uranus");
        JRadioButton neptune = createRadioButton("Neptune");

        ButtonGroup group = new ButtonGroup();

        JPanel planetPanel = new JPanel(
                new GridLayout(4, 2, 4, 5)
        );

        planetPanel.setOpaque(false);

        JRadioButton[] planets = {
                mercury,
                venus,
                earth,
                mars,
                jupiter,
                saturn,
                uranus,
                neptune
        };

        for (JRadioButton planet : planets) {

            group.add(planet);
            planetPanel.add(planet);
        }

        addRow(planetPanel, 0, 14);

        // Second separator
        addRow(createSeparator(), 0, 10);

        // ==============================
        // PLANET INFORMATION
        // ==============================

        JLabel planetInformation =
                new JLabel("Planet information:");

        planetInformation.setFont(SECTION_FONT);
        planetInformation.setForeground(PRIMARY_TEXT);

        addRow(planetInformation, 0, 10);

        // Third separator
        addRow(createSeparator(), 0, 10);

        // ==============================
        // SELECTED PLANET
        // ==============================

        JLabel selectedPlanet =
                createLabel("Selected planet: ");

        JTextField selectedPlanetText =
                createTextField();

        addIndicator(selectedPlanet, selectedPlanetText);

        // ==============================
        // RADIUS
        // ==============================

        JLabel radius = createLabel("Radius: ");

        JTextField radiusText = createTextField();

        addIndicator(radius, radiusText);

        // ==============================
        // DISTANCE FROM THE SUN
        // ==============================

        JLabel distance =
                createLabel("Distance from the sun: ");

        JTextField distanceText = createTextField();

        addIndicator(distance, distanceText);

        // ==============================
        // ORBITAL PERIOD
        // ==============================

        JLabel orbitalPeriod =
                createLabel("Orbital period: ");

        JTextField orbitalPeriodText =
                createTextField();

        addIndicator(orbitalPeriod, orbitalPeriodText);

        // ==============================
        // ORBITAL SPEED
        // ==============================

        JLabel orbitalSpeed =
                createLabel("Orbital speed: ");

        JTextField orbitalSpeedText =
                createTextField();

        addIndicator(orbitalSpeed, orbitalSpeedText);

        // ==============================
        // ORBIT COMPLETED AT
        // ==============================

        JLabel percentage =
                createLabel("Orbit completed at: ");

        JTextField percentageText = createTextField();

        addIndicator(percentage, percentageText);

        // ==============================
        // NUMBER OF ORBITS COMPLETED
        // ==============================

        JLabel nbOrbits =
                createLabel("Nb orbits completed: ");

        JTextField nbOrbitsText = createTextField();

        addIndicator(nbOrbits, nbOrbitsText);

        // Keeps all components at the top
        addVerticalSpace();

        // ==============================
        // SCROLL PANE
        // ==============================

        JScrollPane scrollPane = new JScrollPane(content);

        scrollPane.setBorder(null);
        scrollPane.setViewportBorder(null);

        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scrollPane.getViewport().setBackground(
                PANEL_BACKGROUND
        );

        JScrollBar verticalBar =
                scrollPane.getVerticalScrollBar();

        verticalBar.setUnitIncrement(16);

        verticalBar.setPreferredSize(
                new Dimension(8, 0)
        );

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

    // ==================================
    // LAYOUT MANAGEMENT
    // ==================================

    private void addRow(
            Component component,
            int top,
            int bottom) {

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = currentRow++;

        gbc.weightx = 1.0;
        gbc.weighty = 0.0;

        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.anchor = GridBagConstraints.NORTHWEST;

        gbc.insets = new Insets(top, 0, bottom, 0);

        content.add(component, gbc);
    }

    private void addIndicator(
            JLabel label,
            JTextField textField) {

        addRow(label, 0, 3);
        addRow(textField, 0, 8);
    }

    private void addVerticalSpace() {

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = currentRow++;

        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        gbc.fill = GridBagConstraints.BOTH;

        JPanel spacer = new JPanel();

        spacer.setOpaque(false);

        content.add(spacer, gbc);
    }

    // ==================================
    // LABEL
    // ==================================

    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);

        label.setFont(LABEL_FONT);
        label.setForeground(SECONDARY_TEXT);

        label.setHorizontalAlignment(
                SwingConstants.LEFT
        );

        return label;
    }

    // ==================================
    // TEXT FIELD
    // ==================================

    private JTextField createTextField() {

        JTextField textField = new JTextField();

        textField.setEnabled(false);

        textField.setFont(FIELD_FONT);
        textField.setBackground(FIELD_BACKGROUND);
        textField.setForeground(PRIMARY_TEXT);
        textField.setDisabledTextColor(PRIMARY_TEXT);

        textField.setHorizontalAlignment(
                JTextField.CENTER
        );

        textField.setPreferredSize(
                new Dimension(100, 25)
        );

        textField.setMinimumSize(
                new Dimension(0, 25)
        );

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

    // ==================================
    // COMBO BOX
    // ==================================

    private JComboBox<Integer> createComboBox(
            Integer[] choices) {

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
        });

        comboBox.setFont(FIELD_FONT);
        comboBox.setBackground(FIELD_BACKGROUND);
        comboBox.setForeground(PRIMARY_TEXT);

        comboBox.setPreferredSize(
                new Dimension(100, 27)
        );

        comboBox.setMinimumSize(
                new Dimension(0, 27)
        );

        comboBox.setBorder(
                BorderFactory.createLineBorder(BORDER_COLOR)
        );

        comboBox.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        comboBox.setRenderer(new DefaultListCellRenderer() {

            @Override
            public Component getListCellRendererComponent(
                    JList<?> list,
                    Object value,
                    int index,
                    boolean isSelected,
                    boolean cellHasFocus) {

                JLabel label = (JLabel)
                        super.getListCellRendererComponent(
                                list,
                                value,
                                index,
                                isSelected,
                                cellHasFocus
                        );

                label.setHorizontalAlignment(
                        SwingConstants.CENTER
                );

                label.setForeground(PRIMARY_TEXT);

                label.setBackground(
                        isSelected && index >= 0
                                ? PRIMARY_BUTTON
                                : FIELD_BACKGROUND
                );

                label.setOpaque(true);

                return label;
            }
        });

        return comboBox;
    }

    // ==================================
    // BUTTON
    // ==================================

    private JButton createButton(
            String text,
            Color background,
            Color hoverColor) {

        JButton button = new JButton(text);

        button.setFont(BUTTON_FONT);
        button.setForeground(PRIMARY_TEXT);
        button.setBackground(background);

        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);

        button.setBorder(
                new EmptyBorder(5, 3, 5, 3)
        );

        button.setPreferredSize(
                new Dimension(60, 30)
        );

        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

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

    // ==================================
    // RADIO BUTTON
    // ==================================

    private JRadioButton createRadioButton(String text) {

        JRadioButton radioButton =
                new JRadioButton(text);

        radioButton.setFont(LABEL_FONT);
        radioButton.setForeground(PRIMARY_TEXT);
        radioButton.setBackground(PANEL_BACKGROUND);

        radioButton.setOpaque(false);

        radioButton.setHorizontalAlignment(
                SwingConstants.LEFT
        );

        radioButton.setBorder(
                new EmptyBorder(0, 0, 0, 0)
        );

        radioButton.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        return radioButton;
    }

    // ==================================
    // SEPARATOR
    // ==================================

    private JSeparator createSeparator() {

        JSeparator separator = new JSeparator();

        separator.setForeground(BORDER_COLOR);
        separator.setBackground(BORDER_COLOR);

        separator.setPreferredSize(
                new Dimension(0, 2)
        );

        return separator;
    }

    // ==================================
    // SCROLLBAR BUTTON
    // ==================================

    private JButton createEmptyButton() {

        JButton button = new JButton();

        Dimension zero = new Dimension(0, 0);

        button.setPreferredSize(zero);
        button.setMinimumSize(zero);
        button.setMaximumSize(zero);

        return button;
    }

    // ==================================
    // RESPONSIVE SCROLLABLE CONTENT
    // ==================================

    private static class ScrollableContent
            extends JPanel implements Scrollable {

        @Override
        public Dimension getPreferredScrollableViewportSize() {

            return getPreferredSize();
        }

        @Override
        public int getScrollableUnitIncrement(
                Rectangle visibleRect,
                int orientation,
                int direction) {

            return 16;
        }

        @Override
        public int getScrollableBlockIncrement(
                Rectangle visibleRect,
                int orientation,
                int direction) {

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
}
