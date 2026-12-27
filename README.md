
# Solar System Simulator

![Version](https://img.shields.io/badge/version-1.0-blue)
![Language](https://img.shields.io/badge/language-Java-orange)
![GUI](https://img.shields.io/badge/GUI-Java%20Swing-red)
![Architecture](https://img.shields.io/badge/architecture-MVC-green)
![Status](https://img.shields.io/badge/status-In%20Development-yellow)

## 1. Project Overview

Solar System Simulator is an interactive desktop application developed in Java that simulates the orbital motion of the eight planets around the Sun.

The project combines software engineering, object-oriented programming, mathematical modeling, and orbital mechanics to provide an educational and visually accessible representation of the Solar System.

The simulation is based on Keplerian orbital mechanics, allowing planets to follow elliptical trajectories and vary their orbital velocity according to their distance from the Sun.

One of the main objectives of this project is to develop a maintainable and extensible software architecture while applying mathematical and physical concepts to a practical application.

## 2. Simulation Preview

![Solar System Simulator Demo](docs/demo.gif)

*Version 1.0 — Solar System simulation and interactive information panel.*

## 3. Features

### Orbital Simulation

- Simulation of all eight planets around the Sun.
- Elliptical orbits based on planetary orbital eccentricities.
- Variable orbital velocities based on Keplerian mechanics.
- Individual orbital periods based on astronomical reference data.
- Real-time calculation of planetary positions.
- Planetary textures for a more realistic visual representation.

### Simulation Controls

- Start, stop, and restart the simulation.
- Adjustable simulation speed from 1× to 100×.
- Real-time tracking of elapsed simulation time.
- Resizable and scrollable information panel.

### Interactive Planet Selection

- Select any of the eight planets using interactive thumbnails.
- Display the selected planet's image, classification, and position relative to the Sun.
- Access physical characteristics and real-time orbital information.

### Planetary Characteristics

The following physical characteristics are available for each planet:

- Mean diameter
- Mass
- Surface gravity
- Mean density
- Orbital period
- Rotation period
- Orbital eccentricity

### Live Simulation Data

The following indicators are updated throughout the simulation:

- Current distance from the Sun
- Instantaneous orbital speed
- Number of completed orbits
- Orbital completion percentage
- Visual orbital progress bar

## 4. How the Simulation Works

The simulation uses a time-based update mechanism to calculate the position of each planet independently.

At its default speed, one second of real time corresponds to one Earth day in the simulation.

| Acceleration | Simulated time per real second |
|---|---:|
| 1× | 1 Earth day |
| 2× | 2 Earth days |
| 5× | 5 Earth days |
| 10× | 10 Earth days |
| 50× | 50 Earth days |
| 100× | 100 Earth days |

A Swing Timer runs at a target interval of 16 milliseconds, corresponding to approximately 60 updates per second under normal conditions.

At each update:

1. The elapsed real time since the previous update is calculated.
2. The simulation time is updated according to the selected acceleration factor.
3. Planetary positions are calculated using the orbital model.
4. The graphical representation of the Solar System is refreshed.
5. The dynamic indicators of the selected planet are updated.

Using the actual elapsed time rather than a fixed time increment reduces the simulation's dependence on the rendering frame rate.

All planets initially start at their aphelion, the farthest point of their orbit from the Sun. This provides a consistent starting configuration but does not represent their actual astronomical positions at a specific date.

## 5. Software Architecture

The application follows the **Model-View-Controller (MVC)** architectural pattern.

This architecture separates simulation logic, user interactions, and graphical rendering, improving maintainability and allowing new features to be introduced with limited changes to existing components.

### Model-View-Controller

```mermaid
flowchart TD
    U[User] --> V[View]
    V -->|User actions| C[Controller]
    C -->|Simulation commands| M[Model]
    M -->|Simulation state and data| C
    C -->|Updated information| V
    V -->|Graphical representation| U
```

### Model

The Model is responsible for representing the Solar System, managing the simulation state, and performing mathematical and physical calculations.

| Class | Responsibility |
|---|---|
| `SolarSystem` | Initializes and manages celestial bodies and their reference data. |
| `Planet` | Represents a celestial body and calculates its physical characteristics. |
| `PlanetType` | Defines celestial body classifications using an enumeration. |
| `Orbit` | Implements orbital mechanics and calculates planetary positions, distances, and velocities. |
| `Position` | Represents two-dimensional coordinates using an immutable Java record. |
| `Simulator` | Manages simulation time, acceleration, and execution state. |

### View

The View is responsible for displaying information and rendering the Solar System.

| Class | Responsibility |
|---|---|
| `SystemDisplay` | Renders celestial bodies and their orbital trajectories. |
| `Parameters` | Displays simulation controls, planet selection, and physical indicators. |
| `PlanetRenderer` | Handles the graphical rendering of planetary images. |
| `PlanetImageRepository` | Loads and caches planetary images and thumbnails. |
| `SimulationTimer` | Coordinates periodic simulation updates and interface refreshes. |

### Controller

The `Controleur` class acts as an intermediary between the Model and the View.

Its responsibilities include:

- Processing user interactions.
- Controlling the simulation state.
- Managing the selected planet.
- Providing access to planetary characteristics.
- Providing real-time orbital information to the View.

Physical calculations remain within the Model, while graphical rendering and interface formatting remain within the View.

### Application Entry Point

The `Main` class initializes the application and assembles the different MVC components.

### Project Structure

```text
Solar-System/
│
├── domain/
│   ├── Controleur.java
│   ├── SolarSystem.java
│   ├── Planet.java
│   ├── PlanetType.java
│   ├── Orbit.java
│   ├── Position.java
│   └── Simulator.java
│
├── view/
│   ├── Parameters.java
│   ├── SystemDisplay.java
│   ├── PlanetRenderer.java
│   ├── PlanetImageRepository.java
│   └── SimulationTimer.java
│
└── Main.java
```

Planetary images are stored as application resources and accessed through the `/planets/` resource directory.

### Software Engineering Principles

The project applies several software engineering principles and programming concepts:

- Object-Oriented Programming (OOP)
- Model-View-Controller architecture
- Encapsulation
- Separation of Concerns
- Single Responsibility Principle
- Enumeration types
- Immutable data structures
- Event-driven programming
- Resource caching
- Dynamic generation of user interface components

Planet selection components are generated from the Model rather than relying on predefined planet names or fixed indices.

Planetary images are shared through a centralized cache, avoiding unnecessary resource loading and duplication.

## 6. Orbital Mechanics and Physical Modeling

The simulation uses a simplified Keplerian orbital model rather than a computationally expensive N-body gravitational simulation.

Each planet follows an independent elliptical orbit around the Sun.

### 6.1 Elliptical Orbits

According to Kepler's first law, planets follow elliptical orbits with the Sun located at one of the two focal points.

The semi-minor axis of an orbit is calculated using its semi-major axis and eccentricity:

> **b = a × √(1 − e²)**

Where:

- **a** is the semi-major axis.
- **b** is the semi-minor axis.
- **e** is the orbital eccentricity.

The distance between the center of the ellipse and one of its focal points is calculated using:

> **c = a × e**

These equations define the shape of each orbital trajectory and allow the Sun to be positioned at a focal point rather than at the center of the ellipse.

### 6.2 Mean Anomaly

The mean anomaly represents the uniform progression of a planet through its orbital period.

> **M(t) = M₀ + (2π / T) × t**

Where:

- **M(t)** is the mean anomaly at time t.
- **M₀** is the initial mean anomaly.
- **T** is the orbital period.
- **t** is the elapsed simulation time.

The initial mean anomaly is set to **π radians** so that every planet starts at its aphelion.

### 6.3 Kepler's Equation

The mean anomaly does not directly describe a planet's position along an elliptical orbit.

Kepler's equation is used to calculate the eccentric anomaly:

> **M = E − e × sin(E)**

Where:

- **M** is the mean anomaly.
- **E** is the eccentric anomaly.
- **e** is the orbital eccentricity.

Since this equation cannot generally be solved using elementary algebra, the simulator uses the Newton-Raphson numerical method:

> **Eₙ₊₁ = Eₙ − [Eₙ − e × sin(Eₙ) − M] / [1 − e × cos(Eₙ)]**

This iterative method provides an efficient approximation of the eccentric anomaly.

### 6.4 Planetary Position

Once the eccentric anomaly is calculated, the planet's two-dimensional position is determined using:

> **x = a × (e − cos(E))**
>
> **y = −b × sin(E)**

These equations correspond to the coordinate convention used by the simulator.

The resulting coordinates are then transformed into screen coordinates for graphical rendering.

### 6.5 Distance from the Sun

The instantaneous physical distance between a planet and the Sun is calculated using:

> **r = a × (1 − e × cos(E))**

Where:

- **r** is the instantaneous distance from the Sun.
- **a** is the physical semi-major axis.
- **e** is the orbital eccentricity.
- **E** is the eccentric anomaly.

Unlike the graphical representation, this calculation uses physical orbital distances expressed in kilometers.

### 6.6 Orbital Velocity

The vis-viva equation is used to calculate the instantaneous orbital speed of each planet:

> **v = √[μ × (2/r − 1/a)]**

Where:

- **v** is the orbital speed.
- **μ** is the Sun's standard gravitational parameter.
- **r** is the current distance from the Sun.
- **a** is the physical semi-major axis.

The solar gravitational parameter used in the simulation is approximately:

> **μ = 1.32712440018 × 10¹¹ km³/s²**

This equation describes why planets travel faster near perihelion and slower near aphelion.

### 6.7 Physical Characteristics

Several planetary characteristics are calculated from their reference mass and mean radius.

| Characteristic | Formula | Purpose |
|---|---|---|
| Mean diameter | D = 2R | Calculates the planetary diameter. |
| Surface gravity | g = GM / R² | Estimates gravitational acceleration at the mean radius. |
| Mean density | ρ = M / V | Calculates the average planetary density. |
| Spherical volume | V = (4/3) × π × R³ | Approximates the volume of a planet. |

Where:

- **G** is the universal gravitational constant.
- **M** is the planetary mass.
- **R** is the mean planetary radius.
- **V** is the estimated planetary volume.

Appropriate unit conversions are applied to express surface gravity in m/s² and mean density in g/cm³.

These calculations avoid storing redundant physical characteristics and ensure that derived values remain consistent with the underlying planetary data.

## 7. Data Accuracy and Visual Scaling

The simulator distinguishes between astronomical reference data, calculated physical data, and adjusted visual dimensions.

Representing the Solar System using its actual proportions would make most planets extremely difficult to observe on a conventional computer screen.

For this reason, planetary sizes and orbital distances are visually adjusted while physical calculations use astronomical reference values.

### 7.1 Astronomical Reference Data

The following parameters are based on approximate real-world astronomical data:

| Parameter | Unit |
|---|---|
| Planetary mass | kg |
| Mean planetary radius | km |
| Orbital period | Earth days |
| Rotation period | Hours |
| Orbital eccentricity | Dimensionless |
| Physical semi-major axis | km |
| Solar gravitational parameter | km³/s² |
| Universal gravitational constant | m³/(kg·s²) |

These parameters are used by the physical model independently of the graphical dimensions.

### 7.2 Calculated Physical Data

The following values are derived from astronomical reference data and the current simulation state:

| Parameter | Unit |
|---|---|
| Mean diameter | km |
| Approximate surface gravity | m/s² |
| Mean density | g/cm³ |
| Instantaneous distance from the Sun | km |
| Instantaneous orbital speed | km/s |
| Completed orbits | Count |
| Orbital completion | % |

These values are calculated rather than manually assigned.

### 7.3 Adjusted Planetary Sizes

The visual dimensions of celestial bodies are intentionally different from their physical dimensions.

| Celestial body | Visual diameter (px) | Physical mean diameter (km) |
|---|---:|---:|
| Sun | 35 | 1,391,400 |
| Mercury | 4 | 4,879.4 |
| Venus | 7 | 12,103.6 |
| Earth | 8 | 12,742 |
| Mars | 5 | 6,779 |
| Jupiter | 20 | 139,822 |
| Saturn | 17 | 116,464 |
| Uranus | 12 | 50,724 |
| Neptune | 12 | 49,244 |

The visual dimensions preserve the general relative size hierarchy of the planets.

For example, Jupiter remains the largest planet, while Mercury remains the smallest.

However, the exact physical size ratios are not preserved. Jupiter's physical diameter is approximately 11 times larger than Earth's, while its graphical diameter is only 2.5 times larger.

This non-proportional scaling improves visibility without affecting the physical calculations.

### 7.4 Adjusted Orbital Distances

Orbital distances are also compressed to ensure that the eight planetary orbits can be displayed within the same application window.

| Planet | Visual semi-major axis (units) | Physical semi-major axis (km) |
|---|---:|---:|
| Mercury | 40 | 57,909,000 |
| Venus | 65 | 108,210,000 |
| Earth | 90 | 149,598,000 |
| Mars | 120 | 227,956,000 |
| Jupiter | 200 | 778,479,000 |
| Saturn | 280 | 1,433,525,000 |
| Uranus | 360 | 2,872,463,000 |
| Neptune | 430 | 4,495,060,000 |

The visual semi-major axes are expressed in graphical coordinate units and are further adjusted according to the available display area.

Although the orbital order and individual eccentricities are preserved, the physical distance ratios between planets are not.

### 7.5 Separation Between Visual and Physical Data

The graphical and physical models use separate distance and size parameters.

Consequently, modifying the graphical diameter of a planet or its visual orbital distance does not directly affect its physical mass, orbital period, calculated velocity, or physical distance from the Sun.

This separation allows the application to remain visually accessible while retaining physically meaningful indicators within the assumptions of the orbital model.

## 8. Scientific Limitations

Although the simulator is based on established physical equations, several simplifications are intentionally introduced.

- **Two-dimensional representation:** Planetary orbital inclinations are not represented.
- **Independent orbits:** Gravitational interactions between planets are not simulated.
- **Fixed orbital parameters:** Orbital elements do not evolve over time.
- **Fixed Sun position:** The motion of the Solar System's barycenter is not simulated.
- **Simplified initial conditions:** All planets start at their aphelion rather than their actual astronomical positions.
- **Non-proportional visual scaling:** Planetary sizes and orbital distances are adjusted independently.
- **Spherical approximation:** Surface gravity and density calculations assume spherical celestial bodies.
- **Simplified rotation:** Rotation periods are available as physical characteristics, but planetary axial rotation is not dynamically rendered.
- **Approximate reference data:** Astronomical constants and planetary parameters are rounded reference values rather than high-precision ephemeris data.

The application is intended for educational and visualization purposes. It is not designed for astronomical predictions, spacecraft trajectory planning, or high-precision scientific calculations.

## 9. Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Java Swing | Graphical user interface |
| Java2D | Rendering planets and orbital trajectories |
| Java Collections Framework | Management of celestial bodies and cached resources |
| Java ImageIO | Loading planetary images |
| Swing Timer | Periodic simulation and interface updates |
| IntelliJ IDEA | Development environment |
| Git | Version control |
| GitHub | Source code hosting and project documentation |

The application relies on the Java standard library and does not require an external graphical framework.

## 10. Getting Started

### Prerequisites

- Java Development Kit (JDK) 17 or later is recommended.
- IntelliJ IDEA or another Java-compatible development environment.
- Git, if cloning the repository from the command line.

### Installation

Clone the repository:

```bash
git clone https://github.com/Jeremie14/Solar-System.git
```

Navigate to the project directory:

```bash
cd Solar-System
```

### Running the Application

1. Open the project in IntelliJ IDEA.
2. Configure a compatible Java SDK.
3. Ensure that the Java source directory is marked as a Sources Root.
4. Ensure that the directory containing the `planets` image folder is marked as a Resources Root.
5. Locate the `Main.java` file.
6. Run the `main()` method.

The Solar System Simulator window should open automatically.

Select a planet to display its physical characteristics, choose an acceleration factor, and press **Start** to begin the simulation.

## 11. Development Roadmap

### Version 1.0 — Core Solar System Simulation

**Completed**

- [x] MVC software architecture
- [x] Simulation of the eight planets
- [x] Elliptical orbital trajectories
- [x] Keplerian orbital mechanics
- [x] Simulation speed controls
- [x] Start, stop, and restart functionality
- [x] Planetary textures
- [x] Interactive planet selection
- [x] Static planetary characteristics
- [x] Real-time orbital indicators
- [x] Orbital progress tracking
- [x] Resizable information panel
- [x] Centralized image caching

### Version 1.1 — Camera and User Interaction

**Planned**

- [ ] Mouse wheel zoom
- [ ] Camera movement using mouse dragging
- [ ] Direct planet selection within the simulation
- [ ] Camera reset functionality

### Version 1.2 — Scientific Visualization

**Planned**

- [ ] Scientific graphs
- [ ] Visualization of orbital velocity over time
- [ ] Visualization of planetary distance from the Sun over time
- [ ] Additional tools for analyzing orbital behavior

### Version 2.0 — Experimental Simulation

**Planned**

- [ ] Standard simulation mode
- [ ] Experimental simulation mode
- [ ] Customizable planetary dimensions
- [ ] Additional configurable simulation parameters

The roadmap represents the current development direction and may evolve as the project grows.

## 12. References and Credits

### Astronomical Data and Scientific Background

Planetary reference values and physical concepts are based on publicly available astronomical information.

Useful scientific references include:

- [NASA Solar System Exploration](https://science.nasa.gov/solar-system/)
- [NASA Planetary Fact Sheet](https://nssdc.gsfc.nasa.gov/planetary/factsheet/)
- [Wikipedia — Solar System](https://en.wikipedia.org/wiki/Solar_System)
- [Wikipedia — Kepler's Laws of Planetary Motion](https://en.wikipedia.org/wiki/Kepler%27s_laws_of_planetary_motion)
- [Wikipedia — Kepler's Equation](https://en.wikipedia.org/wiki/Kepler%27s_equation)
- [Wikipedia — Vis-viva Equation](https://en.wikipedia.org/wiki/Vis-viva_equation)
- [Wikipedia — Newton's Method](https://en.wikipedia.org/wiki/Newton%27s_method)

### Planetary Images

Planetary and solar imagery used in the application was obtained from NASA resources.

Credit belongs to NASA and the respective image creators and contributors.

## 13. Project Status and Source Code

Solar System Simulator is an ongoing personal software engineering project.

The source code is publicly available for educational purposes, technical review, and portfolio evaluation.

The project is designed to demonstrate the practical application of software architecture, object-oriented programming, mathematical modeling, and graphical user interface development.

Version 1.0 represents the completion of the core simulation and establishes the foundation for future development.

## 14. Author

Developed by **Jérémie Pelletier**, Software Engineering student at Université Laval.

[GitHub Profile](https://github.com/Jeremie14)



