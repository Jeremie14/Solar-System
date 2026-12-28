
package domain;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ControleurTest {

    private static final double DELTA = 1e-9;
    private static final int SUN_INDEX = 0;
    private static final int MERCURY_INDEX = 1;
    private static final int EARTH_INDEX = 3;
    private static final int NEPTUNE_INDEX = 8;

    private Controleur createRunningController() {
        Controleur controleur = new Controleur();
        controleur.startSimulation();
        return controleur;
    }

    // NORMAL CASES

    @Test
    void getPlanetsShouldReturnAllCelestialBodies() {
        Controleur controleur = new Controleur();
        List<String> expected = List.of("Sun", "Mercury", "Venus", "Earth", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune");
        assertEquals(expected, controleur.getPlanets().stream().map(Planet::getName).toList());
    }

    @Test
    void getSelectablePlanetsShouldReturnEightPlanets() {
        Controleur controleur = new Controleur();
        assertEquals(8, controleur.getSelectablePlanets().size());
    }

    @Test
    void getSelectablePlanetsShouldExcludeSun() {
        Controleur controleur = new Controleur();
        assertFalse(controleur.getSelectablePlanets().contains(controleur.getPlanets().get(SUN_INDEX)));
    }

    @Test
    void getSelectablePlanetsShouldOnlyContainPlanetsWithOrbit() {
        Controleur controleur = new Controleur();
        assertTrue(controleur.getSelectablePlanets().stream().allMatch(Planet::hasOrbit));
    }

    @Test
    void getSelectablePlanetsShouldBeSortedBySemiMajorAxis() {
        Controleur controleur = new Controleur();
        List<Planet> planets = controleur.getSelectablePlanets();
        for (int i = 1; i < planets.size(); i++) {
            assertTrue(planets.get(i - 1).getOrbit().getSemiMajorAxis() <= planets.get(i).getOrbit().getSemiMajorAxis());
        }
    }

    @Test
    void selectPlanetShouldUpdateSelectedPlanet() {
        Controleur controleur = new Controleur();
        Planet earth = controleur.getPlanets().get(EARTH_INDEX);
        controleur.selectPlanet(earth);
        assertSame(earth, controleur.getSelectedPlanet());
    }

    @Test
    void getSelectedPlanetShouldReturnMercuryByDefault() {
        Controleur controleur = new Controleur();
        assertSame(controleur.getPlanets().get(MERCURY_INDEX), controleur.getSelectedPlanet());
    }

    @Test
    void getSelectedPlanetRankShouldReturnCorrectRank() {
        Controleur controleur = new Controleur();
        controleur.selectPlanet(controleur.getPlanets().get(EARTH_INDEX));
        assertEquals(3, controleur.getSelectedPlanetRank());
    }

    @Test
    void getRadiusXShouldReturnCorrectPlanetRadiusX() {
        Controleur controleur = new Controleur();
        for (int i = 0; i < controleur.getNumberOfPlanets(); i++) {
            assertEquals(controleur.getPlanets().get(i).getRadiusX(), controleur.getRadiusX(i), DELTA);
        }
    }

    @Test
    void getRadiusYShouldReturnCorrectPlanetRadiusY() {
        Controleur controleur = new Controleur();
        for (int i = 0; i < controleur.getNumberOfPlanets(); i++) {
            assertEquals(controleur.getPlanets().get(i).getRadiusY(), controleur.getRadiusY(i), DELTA);
        }
    }

    @Test
    void getColorShouldReturnCorrectPlanetColor() {
        Controleur controleur = new Controleur();
        for (int i = 0; i < controleur.getNumberOfPlanets(); i++) {
            assertEquals(controleur.getPlanets().get(i).getColor(), controleur.getColor(i));
        }
    }

    @Test
    void getNumberOfPlanetsShouldReturnNine() {
        Controleur controleur = new Controleur();
        assertEquals(9, controleur.getNumberOfPlanets());
    }

    @Test
    void getNameShouldReturnCorrectPlanetName() {
        Controleur controleur = new Controleur();
        for (int i = 0; i < controleur.getNumberOfPlanets(); i++) {
            assertEquals(controleur.getPlanets().get(i).getName(), controleur.getName(i));
        }
    }

    @Test
    void hasOrbitShouldReturnCorrectOrbitalState() {
        Controleur controleur = new Controleur();
        assertFalse(controleur.hasOrbit(SUN_INDEX));
        for (int i = 1; i < controleur.getNumberOfPlanets(); i++) {
            assertTrue(controleur.hasOrbit(i));
        }
    }

    @Test
    void getSemiMajorAxisShouldReturnCorrectValue() {
        Controleur controleur = new Controleur();
        for (int i = 1; i < controleur.getNumberOfPlanets(); i++) {
            assertEquals(controleur.getPlanets().get(i).getOrbit().getSemiMajorAxis(), controleur.getSemiMajorAxis(i), DELTA);
        }
    }

    @Test
    void getSemiMinorAxisShouldReturnCorrectValue() {
        Controleur controleur = new Controleur();
        for (int i = 1; i < controleur.getNumberOfPlanets(); i++) {
            assertEquals(controleur.getPlanets().get(i).getOrbit().getSemiMinorAxis(), controleur.getSemiMinorAxis(i), DELTA);
        }
    }

    @Test
    void getFocalOffsetShouldReturnCorrectValue() {
        Controleur controleur = new Controleur();
        for (int i = 1; i < controleur.getNumberOfPlanets(); i++) {
            assertEquals(controleur.getPlanets().get(i).getOrbit().getFocalOffset(), controleur.getFocalOffset(i), DELTA);
        }
    }

    @Test
    void startSimulationShouldStartSimulator() {
        Controleur controleur = new Controleur();
        controleur.startSimulation();
        assertTrue(controleur.isSimulationRunning());
    }

    @Test
    void stopSimulationShouldStopSimulator() {
        Controleur controleur = createRunningController();
        controleur.stopSimulation();
        assertFalse(controleur.isSimulationRunning());
    }

    @Test
    void restartSimulationShouldResetSimulator() {
        Controleur controleur = createRunningController();
        controleur.updateSimulation(100.0);
        controleur.restartSimulation();
        assertEquals(0.0, controleur.getElapsedDays(), DELTA);
        assertFalse(controleur.isSimulationRunning());
    }

    @Test
    void updateSimulationShouldAdvanceElapsedDays() {
        Controleur controleur = createRunningController();
        controleur.updateSimulation(10.0);
        assertEquals(10.0, controleur.getElapsedDays(), DELTA);
    }

    @Test
    void updateSimulationShouldApplyAcceleration() {
        Controleur controleur = createRunningController();
        controleur.setAcceleration(10);
        controleur.updateSimulation(5.0);
        assertEquals(50.0, controleur.getElapsedDays(), DELTA);
    }

    @Test
    void setAccelerationShouldUpdateSimulatorAcceleration() {
        Controleur controleur = new Controleur();
        controleur.setAcceleration(50);
        assertEquals(50, controleur.getAcceleration());
    }

    @Test
    void getAccelerationShouldReturnDefaultAcceleration() {
        Controleur controleur = new Controleur();
        assertEquals(1, controleur.getAcceleration());
    }

    @Test
    void getElapsedDaysShouldReturnCurrentSimulationTime() {
        Controleur controleur = createRunningController();
        controleur.updateSimulation(25.0);
        assertEquals(25.0, controleur.getElapsedDays(), DELTA);
    }

    @Test
    void isSimulationRunningShouldReflectSimulatorState() {
        Controleur controleur = new Controleur();
        assertFalse(controleur.isSimulationRunning());
        controleur.startSimulation();
        assertTrue(controleur.isSimulationRunning());
        controleur.stopSimulation();
        assertFalse(controleur.isSimulationRunning());
    }

    @Test
    void getPlanetPositionShouldUseCorrectPlanetAndElapsedDays() {
        Controleur controleur = createRunningController();
        controleur.updateSimulation(50.0);
        for (int i = 0; i < controleur.getNumberOfPlanets(); i++) {
            assertEquals(controleur.getPlanets().get(i).getPosition(50.0), controleur.getPlanetPosition(i));
        }
    }

    @Test
    void getOrbitalPeriodShouldReturnCorrectPlanetPeriod() {
        Controleur controleur = new Controleur();
        for (int i = 1; i < controleur.getNumberOfPlanets(); i++) {
            assertEquals(controleur.getPlanets().get(i).getOrbit().getOrbitalPeriod(), controleur.getOrbitalPeriod(i), DELTA);
        }
    }

    @Test
    void getOrbitalSpeedShouldUseCorrectPlanetAndElapsedDays() {
        Controleur controleur = createRunningController();
        controleur.updateSimulation(50.0);
        for (int i = 1; i < controleur.getNumberOfPlanets(); i++) {
            assertEquals(controleur.getPlanets().get(i).getOrbit().getOrbitalSpeed(50.0), controleur.getOrbitalSpeed(i), DELTA);
        }
    }

    @Test
    void getDistanceBetweenSunAndPlanetShouldUseCorrectElapsedDays() {
        Controleur controleur = createRunningController();
        controleur.updateSimulation(50.0);
        for (int i = 1; i < controleur.getNumberOfPlanets(); i++) {
            assertEquals(controleur.getPlanets().get(i).getOrbit().getPhysicalDistanceKm(50.0), controleur.getDistanceBetweenSunAndPlanet(i), DELTA);
        }
    }

    @Test
    void getOrbitCompletionPercentageShouldUseCorrectElapsedDays() {
        Controleur controleur = createRunningController();
        controleur.updateSimulation(50.0);
        for (int i = 1; i < controleur.getNumberOfPlanets(); i++) {
            assertEquals(controleur.getPlanets().get(i).getOrbit().getOrbitCompletionPercentage(50.0), controleur.getOrbitCompletionPercentage(i), DELTA);
        }
    }

    @Test
    void getNbCompletedOrbitsShouldUseCorrectElapsedDays() {
        Controleur controleur = createRunningController();
        controleur.updateSimulation(1000.0);
        for (int i = 1; i < controleur.getNumberOfPlanets(); i++) {
            assertEquals(controleur.getPlanets().get(i).getOrbit().getCompletedOrbits(1000.0), controleur.getNbCompletedOrbits(i));
        }
    }

    @Test
    void getSelectedPlanetDiameterShouldReturnCorrectDiameter() {
        Controleur controleur = new Controleur();
        for (Planet planet : controleur.getSelectablePlanets()) {
            controleur.selectPlanet(planet);
            assertEquals(planet.getMeanDiameterKm(), controleur.getSelectedPlanetDiameter(), DELTA);
        }
    }

    @Test
    void getSelectedPlanetMassShouldReturnCorrectMass() {
        Controleur controleur = new Controleur();
        for (Planet planet : controleur.getSelectablePlanets()) {
            controleur.selectPlanet(planet);
            assertEquals(planet.getMassKg(), controleur.getSelectedPlanetMass());
        }
    }

    @Test
    void getSelectedPlanetGravityShouldReturnCorrectGravity() {
        Controleur controleur = new Controleur();
        for (Planet planet : controleur.getSelectablePlanets()) {
            controleur.selectPlanet(planet);
            assertEquals(planet.getSurfaceGravity(), controleur.getSelectedPlanetGravity(), DELTA);
        }
    }

    @Test
    void getSelectedPlanetDensityShouldReturnCorrectDensity() {
        Controleur controleur = new Controleur();
        for (Planet planet : controleur.getSelectablePlanets()) {
            controleur.selectPlanet(planet);
            assertEquals(planet.getMeanDensity(), controleur.getSelectedPlanetDensity(), DELTA);
        }
    }

    @Test
    void getSelectedPlanetRotationPeriodShouldReturnCorrectPeriod() {
        Controleur controleur = new Controleur();
        for (Planet planet : controleur.getSelectablePlanets()) {
            controleur.selectPlanet(planet);
            assertEquals(planet.getRotationPeriodHours(), controleur.getSelectedPlanetRotationPeriod(), DELTA);
        }
    }

    @Test
    void getSelectedPlanetOrbitalPeriodShouldReturnCorrectPeriod() {
        Controleur controleur = new Controleur();
        for (Planet planet : controleur.getSelectablePlanets()) {
            controleur.selectPlanet(planet);
            assertEquals(planet.getOrbit().getOrbitalPeriod(), controleur.getSelectedPlanetOrbitalPeriod(), DELTA);
        }
    }

    @Test
    void getSelectedPlanetEccentricityShouldReturnCorrectEccentricity() {
        Controleur controleur = new Controleur();
        for (Planet planet : controleur.getSelectablePlanets()) {
            controleur.selectPlanet(planet);
            assertEquals(planet.getOrbit().getEccentricity(), controleur.getSelectedPlanetEccentricity(), DELTA);
        }
    }

    @Test
    void getSelectedPlanetDistanceShouldUseCorrectElapsedDays() {
        Controleur controleur = createRunningController();
        controleur.updateSimulation(50.0);
        for (Planet planet : controleur.getSelectablePlanets()) {
            controleur.selectPlanet(planet);
            assertEquals(planet.getOrbit().getPhysicalDistanceKm(50.0), controleur.getSelectedPlanetDistance(), DELTA);
        }
    }

    @Test
    void getSelectedPlanetOrbitalSpeedShouldUseCorrectElapsedDays() {
        Controleur controleur = createRunningController();
        controleur.updateSimulation(50.0);
        for (Planet planet : controleur.getSelectablePlanets()) {
            controleur.selectPlanet(planet);
            assertEquals(planet.getOrbit().getOrbitalSpeed(50.0), controleur.getSelectedPlanetOrbitalSpeed(), DELTA);
        }
    }

    @Test
    void getSelectedPlanetOrbitCompletionShouldUseCorrectElapsedDays() {
        Controleur controleur = createRunningController();
        controleur.updateSimulation(50.0);
        for (Planet planet : controleur.getSelectablePlanets()) {
            controleur.selectPlanet(planet);
            assertEquals(planet.getOrbit().getOrbitCompletionPercentage(50.0), controleur.getSelectedPlanetOrbitCompletion(), DELTA);
        }
    }

    @Test
    void getSelectedPlanetCompletedOrbitsShouldUseCorrectElapsedDays() {
        Controleur controleur = createRunningController();
        controleur.updateSimulation(1000.0);
        for (Planet planet : controleur.getSelectablePlanets()) {
            controleur.selectPlanet(planet);
            assertEquals(planet.getOrbit().getCompletedOrbits(1000.0), controleur.getSelectedPlanetCompletedOrbits());
        }
    }

    // EDGE CASES

    @Test
    void getSelectedPlanetRankShouldReturnOneForMercury() {
        Controleur controleur = new Controleur();
        controleur.selectPlanet(controleur.getPlanets().get(MERCURY_INDEX));
        assertEquals(1, controleur.getSelectedPlanetRank());
    }

    @Test
    void getSelectedPlanetRankShouldReturnEightForNeptune() {
        Controleur controleur = new Controleur();
        controleur.selectPlanet(controleur.getPlanets().get(NEPTUNE_INDEX));
        assertEquals(8, controleur.getSelectedPlanetRank());
    }

    @Test
    void selectPlanetShouldSupportRepeatedSelection() {
        Controleur controleur = new Controleur();
        Planet earth = controleur.getPlanets().get(EARTH_INDEX);
        controleur.selectPlanet(earth);
        controleur.selectPlanet(earth);
        assertSame(earth, controleur.getSelectedPlanet());
        assertEquals(3, controleur.getSelectedPlanetRank());
    }

    @Test
    void getNameShouldSupportFirstAndLastIndex() {
        Controleur controleur = new Controleur();
        assertEquals("Sun", controleur.getName(SUN_INDEX));
        assertEquals("Neptune", controleur.getName(NEPTUNE_INDEX));
    }

    @Test
    void getPlanetPositionShouldReturnOriginForSun() {
        Controleur controleur = createRunningController();
        controleur.updateSimulation(1000.0);
        assertEquals(new Position(0.0, 0.0), controleur.getPlanetPosition(SUN_INDEX));
    }

    @Test
    void getPlanetPositionShouldReturnInitialPositionAtZeroDays() {
        Controleur controleur = new Controleur();
        for (int i = 0; i < controleur.getNumberOfPlanets(); i++) {
            assertEquals(controleur.getPlanets().get(i).getPosition(0.0), controleur.getPlanetPosition(i));
        }
    }

    @Test
    void updateSimulationShouldNotAdvanceTimeWhenStopped() {
        Controleur controleur = new Controleur();
        controleur.updateSimulation(100.0);
        assertEquals(0.0, controleur.getElapsedDays(), DELTA);
    }

    @Test
    void updateSimulationShouldAcceptZeroDeltaTime() {
        Controleur controleur = createRunningController();
        controleur.updateSimulation(10.0);
        controleur.updateSimulation(0.0);
        assertEquals(10.0, controleur.getElapsedDays(), DELTA);
    }

    @Test
    void updateSimulationShouldSupportFractionalDeltaTime() {
        Controleur controleur = createRunningController();
        controleur.setAcceleration(10);
        controleur.updateSimulation(0.125);
        assertEquals(1.25, controleur.getElapsedDays(), DELTA);
    }

    @Test
    void setAccelerationShouldAcceptMinimumAcceleration() {
        Controleur controleur = new Controleur();
        controleur.setAcceleration(1);
        assertEquals(1, controleur.getAcceleration());
    }

    @Test
    void setAccelerationShouldAcceptMaximumAcceleration() {
        Controleur controleur = new Controleur();
        controleur.setAcceleration(100);
        assertEquals(100, controleur.getAcceleration());
    }

    @Test
    void updateSimulationShouldWorkAtMaximumAcceleration() {
        Controleur controleur = createRunningController();
        controleur.setAcceleration(100);
        controleur.updateSimulation(2.0);
        assertEquals(200.0, controleur.getElapsedDays(), DELTA);
    }

    @Test
    void startSimulationShouldSupportRepeatedCalls() {
        Controleur controleur = createRunningController();
        controleur.updateSimulation(10.0);
        controleur.startSimulation();
        assertTrue(controleur.isSimulationRunning());
        assertEquals(10.0, controleur.getElapsedDays(), DELTA);
    }

    @Test
    void stopSimulationShouldSupportRepeatedCalls() {
        Controleur controleur = createRunningController();
        controleur.updateSimulation(10.0);
        controleur.stopSimulation();
        controleur.stopSimulation();
        assertFalse(controleur.isSimulationRunning());
        assertEquals(10.0, controleur.getElapsedDays(), DELTA);
    }

    @Test
    void restartSimulationShouldWorkWhenAlreadyStopped() {
        Controleur controleur = createRunningController();
        controleur.updateSimulation(100.0);
        controleur.stopSimulation();
        controleur.restartSimulation();
        assertEquals(0.0, controleur.getElapsedDays(), DELTA);
        assertFalse(controleur.isSimulationRunning());
    }

    @Test
    void restartSimulationShouldPreserveAcceleration() {
        Controleur controleur = createRunningController();
        controleur.setAcceleration(50);
        controleur.restartSimulation();
        assertEquals(50, controleur.getAcceleration());
    }

    @Test
    void restartSimulationShouldPreserveSelectedPlanet() {
        Controleur controleur = createRunningController();
        Planet earth = controleur.getPlanets().get(EARTH_INDEX);
        controleur.selectPlanet(earth);
        controleur.restartSimulation();
        assertSame(earth, controleur.getSelectedPlanet());
        assertEquals(3, controleur.getSelectedPlanetRank());
    }

    @Test
    void getOrbitCompletionPercentageShouldReturnZeroAtInitialTime() {
        Controleur controleur = new Controleur();
        for (int i = 1; i < controleur.getNumberOfPlanets(); i++) {
            assertEquals(0.0, controleur.getOrbitCompletionPercentage(i), DELTA);
        }
    }

    @Test
    void getNbCompletedOrbitsShouldReturnZeroAtInitialTime() {
        Controleur controleur = new Controleur();
        for (int i = 1; i < controleur.getNumberOfPlanets(); i++) {
            assertEquals(0, controleur.getNbCompletedOrbits(i));
        }
    }

    @Test
    void getOrbitCompletionPercentageShouldReturnZeroAfterFullOrbit() {
        Controleur controleur = createRunningController();
        controleur.updateSimulation(controleur.getOrbitalPeriod(EARTH_INDEX));
        assertEquals(0.0, controleur.getOrbitCompletionPercentage(EARTH_INDEX), DELTA);
        assertEquals(1, controleur.getNbCompletedOrbits(EARTH_INDEX));
    }

    @Test
    void getSelectedPlanetOrbitCompletionShouldReturnZeroAfterRestart() {
        Controleur controleur = createRunningController();
        controleur.updateSimulation(100.0);
        controleur.restartSimulation();
        assertEquals(0.0, controleur.getSelectedPlanetOrbitCompletion(), DELTA);
        assertEquals(0, controleur.getSelectedPlanetCompletedOrbits());
    }

    @Test
    void getSelectedPlanetRotationPeriodShouldSupportRetrogradeRotation() {
        Controleur controleur = new Controleur();
        controleur.selectPlanet(controleur.getPlanets().get(2));
        assertEquals(-5832.5, controleur.getSelectedPlanetRotationPeriod(), DELTA);
    }

    // INVALID INPUTS

    @Test
    void selectPlanetShouldRejectNull() {
        Controleur controleur = new Controleur();
        assertThrows(IllegalArgumentException.class, () -> controleur.selectPlanet(null));
    }

    @Test
    void selectPlanetShouldRejectSun() {
        Controleur controleur = new Controleur();
        assertThrows(IllegalArgumentException.class, () -> controleur.selectPlanet(controleur.getPlanets().get(SUN_INDEX)));
    }

    @Test
    void selectPlanetShouldRejectPlanetFromAnotherSolarSystem() {
        Controleur controleur = new Controleur();
        SolarSystem solarSystem = new SolarSystem();
        assertThrows(IllegalArgumentException.class, () -> controleur.selectPlanet(solarSystem.getPlanets().get(EARTH_INDEX)));
    }

    @Test
    void selectPlanetShouldPreserveSelectionAfterInvalidInput() {
        Controleur controleur = new Controleur();
        Planet earth = controleur.getPlanets().get(EARTH_INDEX);
        controleur.selectPlanet(earth);
        assertThrows(IllegalArgumentException.class, () -> controleur.selectPlanet(null));
        assertThrows(IllegalArgumentException.class, () -> controleur.selectPlanet(controleur.getPlanets().get(SUN_INDEX)));
        assertSame(earth, controleur.getSelectedPlanet());
        assertEquals(3, controleur.getSelectedPlanetRank());
    }

    @Test
    void indexedMethodsShouldRejectNegativeIndex() {
        Controleur controleur = new Controleur();
        assertInvalidIndex(controleur, -1);
    }

    @Test
    void indexedMethodsShouldRejectIndexEqualToPlanetCount() {
        Controleur controleur = new Controleur();
        assertInvalidIndex(controleur, controleur.getNumberOfPlanets());
    }

    @Test
    void indexedMethodsShouldRejectExtremeIndices() {
        Controleur controleur = new Controleur();
        assertInvalidIndex(controleur, Integer.MIN_VALUE);
        assertInvalidIndex(controleur, Integer.MAX_VALUE);
    }

    private void assertInvalidIndex(Controleur controleur, int index) {
        assertAll(
                () -> assertThrows(IndexOutOfBoundsException.class, () -> controleur.getRadiusX(index)),
                () -> assertThrows(IndexOutOfBoundsException.class, () -> controleur.getRadiusY(index)),
                () -> assertThrows(IndexOutOfBoundsException.class, () -> controleur.getColor(index)),
                () -> assertThrows(IndexOutOfBoundsException.class, () -> controleur.getName(index)),
                () -> assertThrows(IndexOutOfBoundsException.class, () -> controleur.hasOrbit(index)),
                () -> assertThrows(IndexOutOfBoundsException.class, () -> controleur.getSemiMajorAxis(index)),
                () -> assertThrows(IndexOutOfBoundsException.class, () -> controleur.getSemiMinorAxis(index)),
                () -> assertThrows(IndexOutOfBoundsException.class, () -> controleur.getFocalOffset(index)),
                () -> assertThrows(IndexOutOfBoundsException.class, () -> controleur.getPlanetPosition(index)),
                () -> assertThrows(IndexOutOfBoundsException.class, () -> controleur.getOrbitalPeriod(index)),
                () -> assertThrows(IndexOutOfBoundsException.class, () -> controleur.getOrbitalSpeed(index)),
                () -> assertThrows(IndexOutOfBoundsException.class, () -> controleur.getDistanceBetweenSunAndPlanet(index)),
                () -> assertThrows(IndexOutOfBoundsException.class, () -> controleur.getOrbitCompletionPercentage(index)),
                () -> assertThrows(IndexOutOfBoundsException.class, () -> controleur.getNbCompletedOrbits(index))
        );
    }

    @Test
    void setAccelerationShouldRejectInvalidValues() {
        Controleur controleur = new Controleur();
        for (int acceleration : new int[]{0, -1, 101, Integer.MIN_VALUE, Integer.MAX_VALUE}) {
            assertThrows(IllegalArgumentException.class, () -> controleur.setAcceleration(acceleration));
        }
    }

    @Test
    void setAccelerationShouldPreservePreviousAccelerationAfterException() {
        Controleur controleur = new Controleur();
        controleur.setAcceleration(50);
        assertThrows(IllegalArgumentException.class, () -> controleur.setAcceleration(101));
        assertEquals(50, controleur.getAcceleration());
    }

    @Test
    void updateSimulationShouldRejectInvalidDeltaTimeWhenRunning() {
        Controleur controleur = createRunningController();
        for (double deltaTime : new double[]{-1.0, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY}) {
            assertThrows(IllegalArgumentException.class, () -> controleur.updateSimulation(deltaTime));
        }
    }

    @Test
    void updateSimulationShouldRejectInvalidDeltaTimeWhenStopped() {
        Controleur controleur = new Controleur();
        for (double deltaTime : new double[]{-1.0, Double.NaN, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY}) {
            assertThrows(IllegalArgumentException.class, () -> controleur.updateSimulation(deltaTime));
        }
    }

    @Test
    void updateSimulationShouldPreserveStateAfterInvalidInput() {
        Controleur controleur = createRunningController();
        controleur.setAcceleration(10);
        controleur.updateSimulation(5.0);
        assertThrows(IllegalArgumentException.class, () -> controleur.updateSimulation(-1.0));
        assertEquals(50.0, controleur.getElapsedDays(), DELTA);
        assertEquals(10, controleur.getAcceleration());
        assertTrue(controleur.isSimulationRunning());
    }

    @Test
    void updateSimulationShouldPropagateArithmeticException() {
        Controleur controleur = createRunningController();
        controleur.setAcceleration(100);
        controleur.updateSimulation(1.0);
        assertThrows(ArithmeticException.class, () -> controleur.updateSimulation(Double.MAX_VALUE));
        assertEquals(100.0, controleur.getElapsedDays(), DELTA);
    }

    @Test
    void getPlanetsShouldRejectExternalModification() {
        Controleur controleur = new Controleur();
        assertThrows(UnsupportedOperationException.class, () -> controleur.getPlanets().clear());
        assertEquals(9, controleur.getNumberOfPlanets());
    }

    @Test
    void getSelectablePlanetsShouldRejectExternalModification() {
        Controleur controleur = new Controleur();
        assertThrows(UnsupportedOperationException.class, () -> controleur.getSelectablePlanets().clear());
        assertEquals(8, controleur.getSelectablePlanets().size());
    }

    // INTEGRATION ROBUSTNESS

    @Test
    void selectPlanetShouldRemainConsistentAcrossAllPlanets() {
        Controleur controleur = new Controleur();
        List<Planet> planets = controleur.getSelectablePlanets();
        for (int i = 0; i < planets.size(); i++) {
            controleur.selectPlanet(planets.get(i));
            assertSame(planets.get(i), controleur.getSelectedPlanet());
            assertEquals(i + 1, controleur.getSelectedPlanetRank());
        }
    }

    @Test
    void selectPlanetShouldPreserveSimulationState() {
        Controleur controleur = createRunningController();
        controleur.setAcceleration(10);
        controleur.updateSimulation(5.0);
        for (Planet planet : controleur.getSelectablePlanets()) {
            controleur.selectPlanet(planet);
            assertEquals(50.0, controleur.getElapsedDays(), DELTA);
            assertEquals(10, controleur.getAcceleration());
            assertTrue(controleur.isSimulationRunning());
        }
    }

    @Test
    void selectedPlanetShouldRemainUnchangedDuringSimulation() {
        Controleur controleur = createRunningController();
        Planet earth = controleur.getPlanets().get(EARTH_INDEX);
        controleur.selectPlanet(earth);
        for (int i = 0; i < 1000; i++) {
            controleur.updateSimulation(0.1);
            assertSame(earth, controleur.getSelectedPlanet());
            assertEquals(3, controleur.getSelectedPlanetRank());
        }
    }

    @Test
    void selectedPlanetIndicatorsShouldRemainConsistentWithIndexedMethods() {
        Controleur controleur = createRunningController();
        controleur.updateSimulation(1000.0);
        for (Planet planet : controleur.getSelectablePlanets()) {
            controleur.selectPlanet(planet);
            int index = controleur.getPlanets().indexOf(planet);
            assertEquals(controleur.getOrbitalPeriod(index), controleur.getSelectedPlanetOrbitalPeriod(), DELTA);
            assertEquals(controleur.getOrbitalSpeed(index), controleur.getSelectedPlanetOrbitalSpeed(), DELTA);
            assertEquals(controleur.getDistanceBetweenSunAndPlanet(index), controleur.getSelectedPlanetDistance(), DELTA);
            assertEquals(controleur.getOrbitCompletionPercentage(index), controleur.getSelectedPlanetOrbitCompletion(), DELTA);
            assertEquals(controleur.getNbCompletedOrbits(index), controleur.getSelectedPlanetCompletedOrbits());
        }
    }

    @Test
    void selectedPlanetPhysicalIndicatorsShouldRemainConstantOverTime() {
        Controleur controleur = createRunningController();
        controleur.selectPlanet(controleur.getPlanets().get(EARTH_INDEX));
        double diameter = controleur.getSelectedPlanetDiameter();
        double mass = controleur.getSelectedPlanetMass();
        double gravity = controleur.getSelectedPlanetGravity();
        double density = controleur.getSelectedPlanetDensity();
        double rotationPeriod = controleur.getSelectedPlanetRotationPeriod();
        double orbitalPeriod = controleur.getSelectedPlanetOrbitalPeriod();
        double eccentricity = controleur.getSelectedPlanetEccentricity();

        for (int i = 0; i < 100; i++) {
            controleur.updateSimulation(10.0);
            assertEquals(diameter, controleur.getSelectedPlanetDiameter(), DELTA);
            assertEquals(mass, controleur.getSelectedPlanetMass());
            assertEquals(gravity, controleur.getSelectedPlanetGravity(), DELTA);
            assertEquals(density, controleur.getSelectedPlanetDensity(), DELTA);
            assertEquals(rotationPeriod, controleur.getSelectedPlanetRotationPeriod(), DELTA);
            assertEquals(orbitalPeriod, controleur.getSelectedPlanetOrbitalPeriod(), DELTA);
            assertEquals(eccentricity, controleur.getSelectedPlanetEccentricity(), DELTA);
        }
    }

    @Test
    void orbitalIndicatorsShouldRemainSynchronizedWithSimulationTime() {
        Controleur controleur = createRunningController();
        Planet earth = controleur.getPlanets().get(EARTH_INDEX);
        controleur.selectPlanet(earth);
        Orbit orbit = earth.getOrbit();

        for (int day = 1; day <= 1000; day++) {
            controleur.updateSimulation(1.0);
            assertEquals(day, controleur.getElapsedDays(), DELTA);
            assertEquals(earth.getPosition(day), controleur.getPlanetPosition(EARTH_INDEX));
            assertEquals(orbit.getPhysicalDistanceKm(day), controleur.getSelectedPlanetDistance(), DELTA);
            assertEquals(orbit.getOrbitalSpeed(day), controleur.getSelectedPlanetOrbitalSpeed(), DELTA);
            assertEquals(orbit.getOrbitCompletionPercentage(day), controleur.getSelectedPlanetOrbitCompletion(), DELTA);
            assertEquals(orbit.getCompletedOrbits(day), controleur.getSelectedPlanetCompletedOrbits());
        }
    }

    @Test
    void stopSimulationShouldFreezeOrbitalIndicators() {
        Controleur controleur = createRunningController();
        controleur.selectPlanet(controleur.getPlanets().get(EARTH_INDEX));
        controleur.updateSimulation(50.0);
        controleur.stopSimulation();
        Position position = controleur.getPlanetPosition(EARTH_INDEX);
        double distance = controleur.getSelectedPlanetDistance();
        double speed = controleur.getSelectedPlanetOrbitalSpeed();
        double completion = controleur.getSelectedPlanetOrbitCompletion();
        int completedOrbits = controleur.getSelectedPlanetCompletedOrbits();

        controleur.updateSimulation(1000.0);

        assertEquals(50.0, controleur.getElapsedDays(), DELTA);
        assertEquals(position, controleur.getPlanetPosition(EARTH_INDEX));
        assertEquals(distance, controleur.getSelectedPlanetDistance(), DELTA);
        assertEquals(speed, controleur.getSelectedPlanetOrbitalSpeed(), DELTA);
        assertEquals(completion, controleur.getSelectedPlanetOrbitCompletion(), DELTA);
        assertEquals(completedOrbits, controleur.getSelectedPlanetCompletedOrbits());
    }

    @Test
    void restartSimulationShouldRestoreInitialOrbitalIndicators() {
        Controleur controleur = new Controleur();
        controleur.selectPlanet(controleur.getPlanets().get(EARTH_INDEX));
        Position initialPosition = controleur.getPlanetPosition(EARTH_INDEX);
        double initialDistance = controleur.getSelectedPlanetDistance();
        double initialSpeed = controleur.getSelectedPlanetOrbitalSpeed();

        controleur.startSimulation();
        controleur.updateSimulation(1000.0);
        controleur.restartSimulation();

        assertEquals(initialPosition, controleur.getPlanetPosition(EARTH_INDEX));
        assertEquals(initialDistance, controleur.getSelectedPlanetDistance(), DELTA);
        assertEquals(initialSpeed, controleur.getSelectedPlanetOrbitalSpeed(), DELTA);
        assertEquals(0.0, controleur.getSelectedPlanetOrbitCompletion(), DELTA);
        assertEquals(0, controleur.getSelectedPlanetCompletedOrbits());
        assertEquals(0.0, controleur.getElapsedDays(), DELTA);
        assertFalse(controleur.isSimulationRunning());
    }

    @Test
    void accelerationChangesShouldKeepOrbitalIndicatorsSynchronized() {
        Controleur controleur = createRunningController();
        Planet earth = controleur.getPlanets().get(EARTH_INDEX);
        controleur.selectPlanet(earth);

        controleur.setAcceleration(1);
        controleur.updateSimulation(10.0);
        controleur.setAcceleration(5);
        controleur.updateSimulation(10.0);
        controleur.setAcceleration(100);
        controleur.updateSimulation(10.0);

        assertEquals(1060.0, controleur.getElapsedDays(), DELTA);
        assertEquals(earth.getPosition(1060.0), controleur.getPlanetPosition(EARTH_INDEX));
        assertEquals(earth.getOrbit().getPhysicalDistanceKm(1060.0), controleur.getSelectedPlanetDistance(), DELTA);
        assertEquals(earth.getOrbit().getOrbitalSpeed(1060.0), controleur.getSelectedPlanetOrbitalSpeed(), DELTA);
        assertEquals(earth.getOrbit().getOrbitCompletionPercentage(1060.0), controleur.getSelectedPlanetOrbitCompletion(), DELTA);
        assertEquals(earth.getOrbit().getCompletedOrbits(1060.0), controleur.getSelectedPlanetCompletedOrbits());
    }

    @Test
    void getSelectablePlanetsShouldRemainConsistentAcrossCalls() {
        Controleur controleur = new Controleur();
        List<Planet> expected = controleur.getSelectablePlanets();
        for (int i = 0; i < 100; i++) {
            assertEquals(expected, controleur.getSelectablePlanets());
        }
    }

    @Test
    void getPlanetsShouldPreservePlanetReferences() {
        Controleur controleur = new Controleur();
        List<Planet> first = controleur.getPlanets();
        List<Planet> second = controleur.getPlanets();
        for (int i = 0; i < first.size(); i++) {
            assertSame(first.get(i), second.get(i));
        }
    }

    @Test
    void selectablePlanetsShouldReferenceOriginalPlanets() {
        Controleur controleur = new Controleur();
        List<Planet> planets = controleur.getPlanets();
        List<Planet> selectablePlanets = controleur.getSelectablePlanets();
        for (int i = 0; i < selectablePlanets.size(); i++) {
            assertSame(planets.get(i + 1), selectablePlanets.get(i));
        }
    }

    @Test
    void controllerInstancesShouldRemainIndependent() {
        Controleur first = createRunningController();
        Controleur second = new Controleur();

        first.selectPlanet(first.getPlanets().get(EARTH_INDEX));
        first.setAcceleration(100);
        first.updateSimulation(10.0);

        assertEquals(1000.0, first.getElapsedDays(), DELTA);
        assertEquals(0.0, second.getElapsedDays(), DELTA);
        assertEquals(1, second.getAcceleration());
        assertEquals("Mercury", second.getSelectedPlanet().getName());
        assertFalse(second.isSimulationRunning());
    }

    @Test
    void simulationShouldRemainConsistentAcrossStartStopCycles() {
        Controleur controleur = new Controleur();
        for (int i = 0; i < 1000; i++) {
            controleur.startSimulation();
            controleur.updateSimulation(1.0);
            controleur.stopSimulation();
            controleur.updateSimulation(1.0);
        }
        assertEquals(1000.0, controleur.getElapsedDays(), DELTA);
        assertFalse(controleur.isSimulationRunning());
    }

    @Test
    void simulationShouldHandleCompleteLifecycleCorrectly() {
        Controleur controleur = new Controleur();
        Planet earth = controleur.getPlanets().get(EARTH_INDEX);
        controleur.selectPlanet(earth);
        controleur.setAcceleration(10);
        controleur.startSimulation();
        controleur.updateSimulation(5.0);
        assertEquals(50.0, controleur.getElapsedDays(), DELTA);
        assertEquals(earth.getPosition(50.0), controleur.getPlanetPosition(EARTH_INDEX));

        controleur.stopSimulation();
        controleur.updateSimulation(100.0);
        assertEquals(50.0, controleur.getElapsedDays(), DELTA);

        controleur.setAcceleration(5);
        controleur.startSimulation();
        controleur.updateSimulation(10.0);
        assertEquals(100.0, controleur.getElapsedDays(), DELTA);
        assertEquals(earth.getPosition(100.0), controleur.getPlanetPosition(EARTH_INDEX));

        controleur.restartSimulation();
        assertEquals(0.0, controleur.getElapsedDays(), DELTA);
        assertEquals(5, controleur.getAcceleration());
        assertSame(earth, controleur.getSelectedPlanet());
        assertFalse(controleur.isSimulationRunning());

        controleur.startSimulation();
        controleur.updateSimulation(2.0);
        assertEquals(10.0, controleur.getElapsedDays(), DELTA);
        assertEquals(earth.getPosition(10.0), controleur.getPlanetPosition(EARTH_INDEX));
    }
}
