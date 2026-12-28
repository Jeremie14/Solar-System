package domain;

import java.awt.Color;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PlanetTest {

    private static final double DELTA = 1e-9;
    private static final double PHYSICAL_DELTA = 1e-3;

    private Orbit createOrbit() {
        return new Orbit(90.0, 0.0167, 365.25, 149_598_000.0);
    }

    private Planet createEarth() {
        return new Planet("Earth", 8.0, 8.0, createOrbit(), Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 23.9345);
    }

    private Planet createSun() {
        return new Planet("Sun", 35.0, 35.0, null, Color.YELLOW, PlanetType.STAR, 695700.0, 1.9885e30, 609.12);
    }

    private Planet createPlanet(double physicalRadiusKm, double massKg) {
        return new Planet("Test Planet", 10.0, 10.0, createOrbit(), Color.GRAY, PlanetType.TERRESTRIAL, physicalRadiusKm, massKg, 24.0);
    }

    // NORMAL CASES

    @Test
    void getNameShouldReturnPlanetName() {
        Planet planet = createEarth();
        assertEquals("Earth", planet.getName());
    }

    @Test
    void getRadiusXShouldReturnVisualRadiusX() {
        Planet planet = createEarth();
        assertEquals(8.0, planet.getRadiusX(), DELTA);
    }

    @Test
    void getRadiusYShouldReturnVisualRadiusY() {
        Planet planet = createEarth();
        assertEquals(8.0, planet.getRadiusY(), DELTA);
    }

    @Test
    void getOrbitShouldReturnAssignedOrbit() {
        Orbit orbit = createOrbit();
        Planet planet = new Planet("Earth", 8.0, 8.0, orbit, Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 23.9345);
        assertSame(orbit, planet.getOrbit());
    }

    @Test
    void getColorShouldReturnAssignedColor() {
        Planet planet = createEarth();
        assertEquals(Color.BLUE, planet.getColor());
    }

    @Test
    void getTypeShouldReturnAssignedPlanetType() {
        Planet planet = createEarth();
        assertEquals(PlanetType.TERRESTRIAL, planet.getType());
    }

    @Test
    void getPhysicalRadiusKmShouldReturnPhysicalRadius() {
        Planet planet = createEarth();
        assertEquals(6371.0, planet.getPhysicalRadiusKm(), DELTA);
    }

    @Test
    void getMeanDiameterKmShouldReturnEarthDiameter() {
        Planet planet = createEarth();
        assertEquals(12742.0, planet.getMeanDiameterKm(), DELTA);
    }

    @Test
    void getMassKgShouldReturnAssignedMass() {
        Planet planet = createEarth();
        assertEquals(5.9722e24, planet.getMassKg());
    }

    @Test
    void getRotationPeriodHoursShouldReturnAssignedPeriod() {
        Planet planet = createEarth();
        assertEquals(23.9345, planet.getRotationPeriodHours(), DELTA);
    }

    @Test
    void getSurfaceGravityShouldReturnEarthGravity() {
        Planet planet = createEarth();
        assertEquals(9.8203, planet.getSurfaceGravity(), PHYSICAL_DELTA);
    }

    @Test
    void getMeanDensityShouldReturnEarthDensity() {
        Planet planet = createEarth();
        assertEquals(5.5134, planet.getMeanDensity(), PHYSICAL_DELTA);
    }

    @Test
    void hasOrbitShouldReturnTrueForEarth() {
        Planet planet = createEarth();
        assertTrue(planet.hasOrbit());
    }

    @Test
    void hasOrbitShouldReturnFalseForSun() {
        Planet sun = createSun();
        assertFalse(sun.hasOrbit());
    }

    @Test
    void getOrbitShouldReturnNullForSun() {
        Planet sun = createSun();
        assertNull(sun.getOrbit());
    }

    @Test
    void getMeanDiameterKmShouldReturnSunDiameter() {
        Planet sun = createSun();
        assertEquals(1391400.0, sun.getMeanDiameterKm(), DELTA);
    }

    @Test
    void getSurfaceGravityShouldReturnSunGravity() {
        Planet sun = createSun();
        assertEquals(274.21, sun.getSurfaceGravity(), 0.1);
    }

    @Test
    void getMeanDensityShouldReturnSunDensity() {
        Planet sun = createSun();
        assertEquals(1.41, sun.getMeanDensity(), 0.01);
    }

    @Test
    void getSurfaceGravityShouldReturnMarsGravity() {
        Planet mars = createPlanet(3389.5, 6.4171e23);
        assertEquals(3.7279, mars.getSurfaceGravity(), PHYSICAL_DELTA);
    }

    @Test
    void getMeanDensityShouldReturnMarsDensity() {
        Planet mars = createPlanet(3389.5, 6.4171e23);
        assertEquals(3.9335, mars.getMeanDensity(), PHYSICAL_DELTA);
    }

    @Test
    void getSurfaceGravityShouldReturnJupiterGravity() {
        Planet jupiter = createPlanet(69911.0, 1.8982e27);
        assertEquals(25.92, jupiter.getSurfaceGravity(), 0.01);
    }

    @Test
    void getMeanDensityShouldReturnJupiterDensity() {
        Planet jupiter = createPlanet(69911.0, 1.8982e27);
        assertEquals(1.326, jupiter.getMeanDensity(), PHYSICAL_DELTA);
    }

    @Test
    void getTypeShouldSupportEveryPlanetType() {
        for (PlanetType type : PlanetType.values()) {
            Orbit orbit = type == PlanetType.STAR ? null : createOrbit();
            Planet planet = new Planet("Test Planet", 10.0, 10.0, orbit, Color.GRAY, type, 6371.0, 5.9722e24, 24.0);
            assertEquals(type, planet.getType());
        }
    }

    // EDGE CASES

    @Test
    void constructorShouldAcceptStarWithoutOrbit() {
        assertDoesNotThrow(() -> createSun());
    }

    @Test
    void getRadiusXAndRadiusYShouldSupportDifferentValues() {
        Planet planet = new Planet("Test Planet", 20.0, 10.0, createOrbit(), Color.GRAY, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 24.0);
        assertEquals(20.0, planet.getRadiusX(), DELTA);
        assertEquals(10.0, planet.getRadiusY(), DELTA);
    }

    @Test
    void getMeanDiameterKmShouldSupportSmallPhysicalRadius() {
        Planet planet = createPlanet(0.001, 1000.0);
        assertEquals(0.002, planet.getMeanDiameterKm(), DELTA);
    }

    @Test
    void getMeanDiameterKmShouldSupportLargePhysicalRadius() {
        Planet planet = createPlanet(1_000_000.0, 1e30);
        assertEquals(2_000_000.0, planet.getMeanDiameterKm(), DELTA);
    }

    @Test
    void getMeanDiameterKmShouldSupportFractionalRadius() {
        Planet planet = createPlanet(12.345, 1e15);
        assertEquals(24.69, planet.getMeanDiameterKm(), DELTA);
    }

    @Test
    void getSurfaceGravityShouldSupportSmallCelestialBody() {
        Planet planet = createPlanet(0.001, 1000.0);
        assertEquals(6.67430e-8, planet.getSurfaceGravity(), 1e-15);
    }

    @Test
    void getMeanDensityShouldSupportSmallCelestialBody() {
        Planet planet = createPlanet(0.001, 1000.0);
        assertEquals(0.2387324146, planet.getMeanDensity(), DELTA);
    }

    @Test
    void getRotationPeriodHoursShouldSupportRetrogradeRotation() {
        Planet venus = new Planet("Venus", 7.0, 7.0, createOrbit(), Color.ORANGE, PlanetType.TERRESTRIAL, 6051.8, 4.8675e24, -5832.5);
        assertEquals(-5832.5, venus.getRotationPeriodHours(), DELTA);
    }

    @Test
    void getRotationPeriodHoursShouldSupportShortRotationPeriod() {
        Planet planet = new Planet("Test Planet", 10.0, 10.0, createOrbit(), Color.GRAY, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 0.01);
        assertEquals(0.01, planet.getRotationPeriodHours(), DELTA);
    }

    @Test
    void getRotationPeriodHoursShouldSupportLongRotationPeriod() {
        Planet planet = new Planet("Test Planet", 10.0, 10.0, createOrbit(), Color.GRAY, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 100000.0);
        assertEquals(100000.0, planet.getRotationPeriodHours(), DELTA);
    }

    @Test
    void getNameShouldSupportSingleCharacter() {
        Planet planet = new Planet("X", 10.0, 10.0, createOrbit(), Color.GRAY, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 24.0);
        assertEquals("X", planet.getName());
    }

    @Test
    void getNameShouldSupportMultipleWords() {
        Planet planet = new Planet("Kepler 452b", 10.0, 10.0, createOrbit(), Color.GRAY, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 24.0);
        assertEquals("Kepler 452b", planet.getName());
    }

    @Test
    void getRadiusXAndRadiusYShouldSupportFractionalValues() {
        Planet planet = new Planet("Test Planet", 0.5, 0.25, createOrbit(), Color.GRAY, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 24.0);
        assertEquals(0.5, planet.getRadiusX(), DELTA);
        assertEquals(0.25, planet.getRadiusY(), DELTA);
    }

    // INVALID INPUTS

    @Test
    void constructorShouldRejectNullName() {
        assertThrows(IllegalArgumentException.class, () -> new Planet(null, 8.0, 8.0, createOrbit(), Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 24.0));
    }

    @Test
    void constructorShouldRejectEmptyName() {
        assertThrows(IllegalArgumentException.class, () -> new Planet("", 8.0, 8.0, createOrbit(), Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 24.0));
    }

    @Test
    void constructorShouldRejectBlankName() {
        assertThrows(IllegalArgumentException.class, () -> new Planet("   ", 8.0, 8.0, createOrbit(), Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 24.0));
    }

    @Test
    void constructorShouldRejectNegativeRadiusX() {
        assertThrows(IllegalArgumentException.class, () -> new Planet("Earth", -8.0, 8.0, createOrbit(), Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 24.0));
    }

    @Test
    void constructorShouldRejectZeroRadiusX() {
        assertThrows(IllegalArgumentException.class, () -> new Planet("Earth", 0.0, 8.0, createOrbit(), Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 24.0));
    }

    @Test
    void constructorShouldRejectNaNRadiusX() {
        assertThrows(IllegalArgumentException.class, () -> new Planet("Earth", Double.NaN, 8.0, createOrbit(), Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 24.0));
    }

    @Test
    void constructorShouldRejectPositiveInfiniteRadiusX() {
        assertThrows(IllegalArgumentException.class, () -> new Planet("Earth", Double.POSITIVE_INFINITY, 8.0, createOrbit(), Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 24.0));
    }

    @Test
    void constructorShouldRejectNegativeInfiniteRadiusX() {
        assertThrows(IllegalArgumentException.class, () -> new Planet("Earth", Double.NEGATIVE_INFINITY, 8.0, createOrbit(), Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 24.0));
    }

    @Test
    void constructorShouldRejectNegativeRadiusY() {
        assertThrows(IllegalArgumentException.class, () -> new Planet("Earth", 8.0, -8.0, createOrbit(), Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 24.0));
    }

    @Test
    void constructorShouldRejectZeroRadiusY() {
        assertThrows(IllegalArgumentException.class, () -> new Planet("Earth", 8.0, 0.0, createOrbit(), Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 24.0));
    }

    @Test
    void constructorShouldRejectNaNRadiusY() {
        assertThrows(IllegalArgumentException.class, () -> new Planet("Earth", 8.0, Double.NaN, createOrbit(), Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 24.0));
    }

    @Test
    void constructorShouldRejectPositiveInfiniteRadiusY() {
        assertThrows(IllegalArgumentException.class, () -> new Planet("Earth", 8.0, Double.POSITIVE_INFINITY, createOrbit(), Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 24.0));
    }

    @Test
    void constructorShouldRejectNegativeInfiniteRadiusY() {
        assertThrows(IllegalArgumentException.class, () -> new Planet("Earth", 8.0, Double.NEGATIVE_INFINITY, createOrbit(), Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 24.0));
    }

    @Test
    void constructorShouldRejectNullColor() {
        assertThrows(IllegalArgumentException.class, () -> new Planet("Earth", 8.0, 8.0, createOrbit(), null, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 24.0));
    }

    @Test
    void constructorShouldRejectNullPlanetType() {
        assertThrows(IllegalArgumentException.class, () -> new Planet("Earth", 8.0, 8.0, createOrbit(), Color.BLUE, null, 6371.0, 5.9722e24, 24.0));
    }

    @Test
    void constructorShouldRejectTerrestrialPlanetWithoutOrbit() {
        assertThrows(IllegalArgumentException.class, () -> new Planet("Earth", 8.0, 8.0, null, Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 24.0));
    }

    @Test
    void constructorShouldRejectGasGiantWithoutOrbit() {
        assertThrows(IllegalArgumentException.class, () -> new Planet("Jupiter", 20.0, 20.0, null, Color.ORANGE, PlanetType.GAS_GIANT, 69911.0, 1.8982e27, 9.925));
    }

    @Test
    void constructorShouldRejectIceGiantWithoutOrbit() {
        assertThrows(IllegalArgumentException.class, () -> new Planet("Neptune", 12.0, 12.0, null, Color.BLUE, PlanetType.ICE_GIANT, 24622.0, 1.02413e26, 16.11));
    }

    @Test
    void constructorShouldRejectNegativePhysicalRadius() {
        assertThrows(IllegalArgumentException.class, () -> createPlanet(-6371.0, 5.9722e24));
    }

    @Test
    void constructorShouldRejectZeroPhysicalRadius() {
        assertThrows(IllegalArgumentException.class, () -> createPlanet(0.0, 5.9722e24));
    }

    @Test
    void constructorShouldRejectNaNPhysicalRadius() {
        assertThrows(IllegalArgumentException.class, () -> createPlanet(Double.NaN, 5.9722e24));
    }

    @Test
    void constructorShouldRejectPositiveInfinitePhysicalRadius() {
        assertThrows(IllegalArgumentException.class, () -> createPlanet(Double.POSITIVE_INFINITY, 5.9722e24));
    }

    @Test
    void constructorShouldRejectNegativeInfinitePhysicalRadius() {
        assertThrows(IllegalArgumentException.class, () -> createPlanet(Double.NEGATIVE_INFINITY, 5.9722e24));
    }

    @Test
    void constructorShouldRejectNegativeMass() {
        assertThrows(IllegalArgumentException.class, () -> createPlanet(6371.0, -5.9722e24));
    }

    @Test
    void constructorShouldRejectZeroMass() {
        assertThrows(IllegalArgumentException.class, () -> createPlanet(6371.0, 0.0));
    }

    @Test
    void constructorShouldRejectNaNMass() {
        assertThrows(IllegalArgumentException.class, () -> createPlanet(6371.0, Double.NaN));
    }

    @Test
    void constructorShouldRejectPositiveInfiniteMass() {
        assertThrows(IllegalArgumentException.class, () -> createPlanet(6371.0, Double.POSITIVE_INFINITY));
    }

    @Test
    void constructorShouldRejectNegativeInfiniteMass() {
        assertThrows(IllegalArgumentException.class, () -> createPlanet(6371.0, Double.NEGATIVE_INFINITY));
    }

    @Test
    void constructorShouldRejectZeroRotationPeriod() {
        assertThrows(IllegalArgumentException.class, () -> new Planet("Earth", 8.0, 8.0, createOrbit(), Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 0.0));
    }

    @Test
    void constructorShouldRejectNaNRotationPeriod() {
        assertThrows(IllegalArgumentException.class, () -> new Planet("Earth", 8.0, 8.0, createOrbit(), Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, Double.NaN));
    }

    @Test
    void constructorShouldRejectPositiveInfiniteRotationPeriod() {
        assertThrows(IllegalArgumentException.class, () -> new Planet("Earth", 8.0, 8.0, createOrbit(), Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, Double.POSITIVE_INFINITY));
    }

    @Test
    void constructorShouldRejectNegativeInfiniteRotationPeriod() {
        assertThrows(IllegalArgumentException.class, () -> new Planet("Earth", 8.0, 8.0, createOrbit(), Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, Double.NEGATIVE_INFINITY));
    }

    // NUMERICAL ROBUSTNESS

    @Test
    void getMeanDiameterKmShouldBeProportionalToPhysicalRadius() {
        Planet firstPlanet = createPlanet(1000.0, 1e20);
        Planet secondPlanet = createPlanet(2000.0, 1e20);
        assertEquals(firstPlanet.getMeanDiameterKm() * 2.0, secondPlanet.getMeanDiameterKm(), DELTA);
    }

    @Test
    void getMeanDiameterKmShouldRemainIndependentOfMass() {
        Planet firstPlanet = createPlanet(6371.0, 1e20);
        Planet secondPlanet = createPlanet(6371.0, 1e25);
        assertEquals(firstPlanet.getMeanDiameterKm(), secondPlanet.getMeanDiameterKm(), DELTA);
    }

    @Test
    void getSurfaceGravityShouldDoubleWhenMassDoubles() {
        Planet firstPlanet = createPlanet(6371.0, 5.9722e24);
        Planet secondPlanet = createPlanet(6371.0, 1.19444e25);
        assertEquals(firstPlanet.getSurfaceGravity() * 2.0, secondPlanet.getSurfaceGravity(), DELTA);
    }

    @Test
    void getSurfaceGravityShouldQuadrupleWhenRadiusIsHalved() {
        Planet firstPlanet = createPlanet(6000.0, 5e24);
        Planet secondPlanet = createPlanet(3000.0, 5e24);
        assertEquals(firstPlanet.getSurfaceGravity() * 4.0, secondPlanet.getSurfaceGravity(), DELTA);
    }

    @Test
    void getSurfaceGravityShouldDecreaseByFactorFourWhenRadiusDoubles() {
        Planet firstPlanet = createPlanet(3000.0, 5e24);
        Planet secondPlanet = createPlanet(6000.0, 5e24);
        assertEquals(firstPlanet.getSurfaceGravity() / 4.0, secondPlanet.getSurfaceGravity(), DELTA);
    }

    @Test
    void getMeanDensityShouldDoubleWhenMassDoubles() {
        Planet firstPlanet = createPlanet(6371.0, 5.9722e24);
        Planet secondPlanet = createPlanet(6371.0, 1.19444e25);
        assertEquals(firstPlanet.getMeanDensity() * 2.0, secondPlanet.getMeanDensity(), DELTA);
    }

    @Test
    void getMeanDensityShouldDecreaseByFactorEightWhenRadiusDoubles() {
        Planet firstPlanet = createPlanet(3000.0, 5e24);
        Planet secondPlanet = createPlanet(6000.0, 5e24);
        assertEquals(firstPlanet.getMeanDensity() / 8.0, secondPlanet.getMeanDensity(), DELTA);
    }

    @Test
    void getMeanDensityShouldIncreaseByFactorEightWhenRadiusIsHalved() {
        Planet firstPlanet = createPlanet(6000.0, 5e24);
        Planet secondPlanet = createPlanet(3000.0, 5e24);
        assertEquals(firstPlanet.getMeanDensity() * 8.0, secondPlanet.getMeanDensity(), DELTA);
    }

    @Test
    void getMeanDensityShouldRemainConstantWhenVolumeAndMassScaleEqually() {
        Planet firstPlanet = createPlanet(3000.0, 1e24);
        Planet secondPlanet = createPlanet(6000.0, 8e24);
        assertEquals(firstPlanet.getMeanDensity(), secondPlanet.getMeanDensity(), DELTA);
    }

    @Test
    void getSurfaceGravityShouldRemainConstantWhenMassScalesWithRadiusSquared() {
        Planet firstPlanet = createPlanet(3000.0, 1e24);
        Planet secondPlanet = createPlanet(6000.0, 4e24);
        assertEquals(firstPlanet.getSurfaceGravity(), secondPlanet.getSurfaceGravity(), DELTA);
    }

    @Test
    void getMeanDiameterKmShouldBeIndependentOfVisualScale() {
        Planet firstPlanet = createEarth();
        Planet secondPlanet = new Planet("Earth", 80.0, 80.0, createOrbit(), Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 23.9345);
        assertEquals(firstPlanet.getMeanDiameterKm(), secondPlanet.getMeanDiameterKm(), DELTA);
    }

    @Test
    void getSurfaceGravityShouldBeIndependentOfVisualScale() {
        Planet firstPlanet = createEarth();
        Planet secondPlanet = new Planet("Earth", 80.0, 80.0, createOrbit(), Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 23.9345);
        assertEquals(firstPlanet.getSurfaceGravity(), secondPlanet.getSurfaceGravity(), DELTA);
    }

    @Test
    void getMeanDensityShouldBeIndependentOfVisualScale() {
        Planet firstPlanet = createEarth();
        Planet secondPlanet = new Planet("Earth", 80.0, 80.0, createOrbit(), Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 23.9345);
        assertEquals(firstPlanet.getMeanDensity(), secondPlanet.getMeanDensity(), DELTA);
    }

    @Test
    void getSurfaceGravityShouldBeIndependentOfOrbit() {
        Planet firstPlanet = createEarth();
        Orbit differentOrbit = new Orbit(200.0, 0.6, 1000.0, 500_000_000.0);
        Planet secondPlanet = new Planet("Earth", 8.0, 8.0, differentOrbit, Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 23.9345);
        assertEquals(firstPlanet.getSurfaceGravity(), secondPlanet.getSurfaceGravity(), DELTA);
    }

    @Test
    void getMeanDensityShouldBeIndependentOfOrbit() {
        Planet firstPlanet = createEarth();
        Orbit differentOrbit = new Orbit(200.0, 0.6, 1000.0, 500_000_000.0);
        Planet secondPlanet = new Planet("Earth", 8.0, 8.0, differentOrbit, Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 23.9345);
        assertEquals(firstPlanet.getMeanDensity(), secondPlanet.getMeanDensity(), DELTA);
    }

    @Test
    void getSurfaceGravityShouldBeIndependentOfRotationPeriod() {
        Planet firstPlanet = createEarth();
        Planet secondPlanet = new Planet("Earth", 8.0, 8.0, createOrbit(), Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 100.0);
        assertEquals(firstPlanet.getSurfaceGravity(), secondPlanet.getSurfaceGravity(), DELTA);
    }

    @Test
    void getMeanDensityShouldBeIndependentOfRotationPeriod() {
        Planet firstPlanet = createEarth();
        Planet secondPlanet = new Planet("Earth", 8.0, 8.0, createOrbit(), Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 100.0);
        assertEquals(firstPlanet.getMeanDensity(), secondPlanet.getMeanDensity(), DELTA);
    }

    @Test
    void physicalCalculationsShouldRemainPositiveAndFinite() {
        Planet[] planets = {
                createEarth(),
                createSun(),
                createPlanet(3389.5, 6.4171e23),
                createPlanet(69911.0, 1.8982e27),
                createPlanet(0.001, 1000.0)
        };

        for (Planet planet : planets) {
            assertAll(
                    () -> assertTrue(Double.isFinite(planet.getMeanDiameterKm())),
                    () -> assertTrue(Double.isFinite(planet.getSurfaceGravity())),
                    () -> assertTrue(Double.isFinite(planet.getMeanDensity())),
                    () -> assertTrue(planet.getMeanDiameterKm() > 0.0),
                    () -> assertTrue(planet.getSurfaceGravity() > 0.0),
                    () -> assertTrue(planet.getMeanDensity() > 0.0)
            );
        }
    }

    @Test
    void physicalCalculationsShouldNotModifyPlanetState() {
        Planet planet = createEarth();
        double initialGravity = planet.getSurfaceGravity();
        double initialDensity = planet.getMeanDensity();
        double initialDiameter = planet.getMeanDiameterKm();

        for (int i = 0; i < 100; i++) {
            assertEquals(initialGravity, planet.getSurfaceGravity(), DELTA);
            assertEquals(initialDensity, planet.getMeanDensity(), DELTA);
            assertEquals(initialDiameter, planet.getMeanDiameterKm(), DELTA);
        }

        assertEquals(6371.0, planet.getPhysicalRadiusKm(), DELTA);
        assertEquals(5.9722e24, planet.getMassKg());
        assertEquals(23.9345, planet.getRotationPeriodHours(), DELTA);
    }

    @Test
    void getMeanDensityShouldCorrectlyConvertKilogramsPerCubicMeter() {
        Planet planet = createPlanet(0.001, 4188.790204786391);
        assertEquals(1.0, planet.getMeanDensity(), DELTA);
    }

    @Test
    void getSurfaceGravityShouldCorrectlyConvertKilometersToMeters() {
        Planet planet = createPlanet(0.001, 1e10);
        assertEquals(0.66743, planet.getSurfaceGravity(), DELTA);
    }

    @Test
    void surfaceGravityAndMeanDensityShouldBePhysicallyConsistent() {
        Planet planet = createEarth();
        double radiusMeters = planet.getPhysicalRadiusKm() * 1000.0;
        double densityKgM3 = planet.getMeanDensity() * 1000.0;
        double expectedGravity = (4.0 / 3.0) * Math.PI * 6.67430e-11 * densityKgM3 * radiusMeters;

        assertEquals(expectedGravity, planet.getSurfaceGravity(), DELTA);
    }

    @Test
    void getPositionShouldReturnInitialPosition() {
        Planet planet = createEarth();
        Position position = planet.getPosition(0.0);
        assertEquals(91.503, position.x(), DELTA);
        assertEquals(0.0, position.y(), DELTA);
    }

    @Test
    void getPositionShouldReturnPositionAtPerihelion() {
        Planet planet = createEarth();
        Position position = planet.getPosition(182.625);
        assertEquals(-88.497, position.x(), DELTA);
        assertEquals(0.0, position.y(), DELTA);
    }

    @Test
    void getPositionShouldReturnOriginForSun() {
        Planet sun = createSun();
        assertEquals(new Position(0.0, 0.0), sun.getPosition(0.0));
    }

    @Test
    void getPositionShouldChangeOverTime() {
        Planet planet = createEarth();
        assertNotEquals(planet.getPosition(0.0), planet.getPosition(100.0));
    }

    @Test
    void getPositionShouldMatchOrbitPosition() {
        Planet planet = createEarth();
        Position expected = planet.getOrbit().getPosition(50.0);
        assertEquals(expected, planet.getPosition(50.0));
    }

    @Test
    void getPositionShouldReturnInitialPositionAfterFullOrbit() {
        Planet planet = createEarth();
        Position initial = planet.getPosition(0.0);
        Position result = planet.getPosition(365.25);
        assertEquals(initial.x(), result.x(), DELTA);
        assertEquals(initial.y(), result.y(), DELTA);
    }

    @Test
    void getPositionShouldReturnInitialPositionAfterMultipleOrbits() {
        Planet planet = createEarth();
        Position initial = planet.getPosition(0.0);
        Position result = planet.getPosition(3652.5);
        assertEquals(initial.x(), result.x(), DELTA);
        assertEquals(initial.y(), result.y(), DELTA);
    }

    @Test
    void getPositionShouldSupportFractionalElapsedDays() {
        Planet planet = createEarth();
        assertEquals(planet.getOrbit().getPosition(0.125), planet.getPosition(0.125));
    }

    @Test
    void getPositionShouldRemainAtOriginForSunAfterElapsedTime() {
        Planet sun = createSun();
        assertEquals(new Position(0.0, 0.0), sun.getPosition(365.25));
    }

    @Test
    void getPositionShouldRemainAtOriginForSunAfterLargeElapsedTime() {
        Planet sun = createSun();
        assertEquals(new Position(0.0, 0.0), sun.getPosition(1e12));
    }

    @Test
    void getPositionShouldAcceptNegativeZero() {
        Planet planet = createEarth();
        assertEquals(planet.getPosition(0.0), planet.getPosition(-0.0));
    }

    @Test
    void getPositionShouldRejectNegativeElapsedDays() {
        Planet planet = createEarth();
        assertThrows(IllegalArgumentException.class, () -> planet.getPosition(-1.0));
    }

    @Test
    void getPositionShouldRejectNaNElapsedDays() {
        Planet planet = createEarth();
        assertThrows(IllegalArgumentException.class, () -> planet.getPosition(Double.NaN));
    }

    @Test
    void getPositionShouldRejectPositiveInfiniteElapsedDays() {
        Planet planet = createEarth();
        assertThrows(IllegalArgumentException.class, () -> planet.getPosition(Double.POSITIVE_INFINITY));
    }

    @Test
    void getPositionShouldRejectNegativeInfiniteElapsedDays() {
        Planet planet = createEarth();
        assertThrows(IllegalArgumentException.class, () -> planet.getPosition(Double.NEGATIVE_INFINITY));
    }

    @Test
    void getPositionShouldRejectNegativeElapsedDaysForSun() {
        Planet sun = createSun();
        assertThrows(IllegalArgumentException.class, () -> sun.getPosition(-1.0));
    }

    @Test
    void getPositionShouldRejectNaNElapsedDaysForSun() {
        Planet sun = createSun();
        assertThrows(IllegalArgumentException.class, () -> sun.getPosition(Double.NaN));
    }

    @Test
    void getPositionShouldRejectPositiveInfiniteElapsedDaysForSun() {
        Planet sun = createSun();
        assertThrows(IllegalArgumentException.class, () -> sun.getPosition(Double.POSITIVE_INFINITY));
    }

    @Test
    void getPositionShouldRejectNegativeInfiniteElapsedDaysForSun() {
        Planet sun = createSun();
        assertThrows(IllegalArgumentException.class, () -> sun.getPosition(Double.NEGATIVE_INFINITY));
    }

    @Test
    void getPositionShouldAlwaysReturnFiniteCoordinates() {
        Planet planet = createEarth();
        for (double day = 0.0; day <= 365.25; day += 0.25) {
            Position position = planet.getPosition(day);
            assertTrue(Double.isFinite(position.x()));
            assertTrue(Double.isFinite(position.y()));
        }
    }

    @Test
    void getPositionShouldRemainStableAfterManyOrbits() {
        Planet planet = createEarth();
        Position expected = planet.getPosition(25.0);
        Position result = planet.getPosition(365.25 * 10000 + 25.0);
        assertEquals(expected.x(), result.x(), DELTA);
        assertEquals(expected.y(), result.y(), DELTA);
    }

    @Test
    void getPositionShouldReturnConsistentResults() {
        Planet planet = createEarth();
        Position expected = planet.getPosition(100.0);
        for (int i = 0; i < 100; i++) {
            assertEquals(expected, planet.getPosition(100.0));
        }
    }

    @Test
    void getPositionShouldBeIndependentOfPreviousCalls() {
        Planet planet = createEarth();
        Position expected = planet.getPosition(50.0);
        planet.getPosition(100.0);
        planet.getPosition(200.0);
        planet.getPosition(0.0);
        assertEquals(expected, planet.getPosition(50.0));
    }

    @Test
    void getPositionShouldRemainContinuousAroundFullOrbit() {
        Planet planet = createEarth();
        Position before = planet.getPosition(365.25 - 1e-6);
        Position after = planet.getPosition(365.25 + 1e-6);
        assertEquals(before.x(), after.x(), 1e-5);
        assertEquals(before.y(), after.y(), 1e-5);
    }

    @Test
    void getPositionShouldRemainIndependentOfVisualRadius() {
        Orbit orbit = createOrbit();
        Planet first = new Planet("Earth", 8.0, 8.0, orbit, Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 23.9345);
        Planet second = new Planet("Earth", 80.0, 80.0, orbit, Color.BLUE, PlanetType.TERRESTRIAL, 6371.0, 5.9722e24, 23.9345);
        assertEquals(first.getPosition(100.0), second.getPosition(100.0));
    }
}