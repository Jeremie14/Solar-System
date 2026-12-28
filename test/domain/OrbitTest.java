package domain;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


class OrbitTest {
    private static final double DELTA = 1e-9;

    @Test
    void getSemiMinorAxisForCircularOrbit() {
        Orbit orbit = new Orbit(100.0, 0.0, 365.25, 149_598_000.0);

        assertEquals(100.0, orbit.getSemiMinorAxis(), 1e-9);
    }

    @Test
    void getSemiMinorAxisForEllipticalOrbit() {
        Orbit orbit = new Orbit(100.0, 0.6, 365.25, 149_598_000.0);

        assertEquals(80.0, orbit.getSemiMinorAxis(), 1e-9);
    }

    @Test
    void getSemiMinorAxisForHighlyEccentricOrbit() {
        Orbit orbit = new Orbit(100.0, 0.96, 365.25, 149_598_000.0);

        assertEquals(28.0, orbit.getSemiMinorAxis(), 1e-9);
    }

    @Test
    void getFocalOffsetForCircularOrbit() {
        Orbit orbit = new Orbit(100.0, 0.0, 365.25, 149_598_000.0);
        double result = orbit.getFocalOffset();
        assertEquals(0.0, result, DELTA);
    }

    @Test
    void getFocalOffsetForEllipticalOrbit() {
        Orbit orbit = new Orbit(100.0, 0.6, 365.25, 149_598_000.0);
        double result = orbit.getFocalOffset();
        assertEquals(60.0, result, DELTA);
    }

    @Test
    void getFocalOffsetForHighlyEccentricOrbit() {
        Orbit orbit = new Orbit(200.0, 0.95, 365.25, 149_598_000.0);
        double result = orbit.getFocalOffset();
        assertEquals(190.0, result, DELTA);
    }

    @Test
    void getMeanAngularSpeedDegreesFor360DayOrbit() {
        Orbit orbit = new Orbit(100.0, 0.6, 360.0, 149_598_000.0);
        double result = orbit.getMeanAngularSpeedDegrees();
        assertEquals(1.0, result, DELTA);
    }

    @Test
    void getMeanAngularSpeedDegreesFor180DayOrbit() {
        Orbit orbit = new Orbit(100.0, 0.6, 180.0, 149_598_000.0);
        double result = orbit.getMeanAngularSpeedDegrees();
        assertEquals(2.0, result, DELTA);
    }

    @Test
    void getMeanAngularSpeedRadiansForTwoDayOrbit() {
        Orbit orbit = new Orbit(100.0, 0.6, 2.0, 149_598_000.0);
        double result = orbit.getMeanAngularSpeedRadians();
        assertEquals(Math.PI, result, DELTA);
    }

    @Test
    void getMeanAngularSpeedRadiansForFourDayOrbit() {
        Orbit orbit = new Orbit(100.0, 0.6, 4.0, 149_598_000.0);
        double result = orbit.getMeanAngularSpeedRadians();
        assertEquals(Math.PI / 2.0, result, DELTA);
    }

    @Test
    void calculateMeanAnomalyAtInitialPosition() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);
        double result = orbit.calculateMeanAnomaly(0.0);
        assertEquals(Math.PI, result, DELTA);
    }

    @Test
    void calculateMeanAnomalyAfterQuarterOrbit() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);
        double result = orbit.calculateMeanAnomaly(25.0);
        assertEquals(3.0 * Math.PI / 2.0, result, DELTA);
    }

    @Test
    void calculateMeanAnomalyAfterHalfOrbit() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);
        double result = orbit.calculateMeanAnomaly(50.0);
        assertEquals(0.0, result, DELTA);
    }

    @Test
    void calculateMeanAnomalyAfterFullOrbit() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);
        double result = orbit.calculateMeanAnomaly(100.0);
        assertEquals(Math.PI, result, DELTA);
    }

    @Test
    void calculateMeanAnomalyAfterMultipleOrbits() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);
        double result = orbit.calculateMeanAnomaly(300.0);
        assertEquals(Math.PI, result, DELTA);
    }

    @Test
    void getPositionAtAphelion() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);
        Position result = orbit.getPosition(0.0);
        assertEquals(160.0, result.x(), DELTA);
        assertEquals(0.0, result.y(), DELTA);
    }

    @Test
    void getPositionAtPerihelion() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);
        Position result = orbit.getPosition(50.0);
        assertEquals(-40.0, result.x(), DELTA);
        assertEquals(0.0, result.y(), DELTA);
    }

    @Test
    void getPositionAfterFullOrbit() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);
        Position initialPosition = orbit.getPosition(0.0);
        Position finalPosition = orbit.getPosition(100.0);
        assertEquals(initialPosition.x(), finalPosition.x(), DELTA);
        assertEquals(initialPosition.y(), finalPosition.y(), DELTA);
    }

    @Test
    void getPositionAfterQuarterCircularOrbit() {
        Orbit orbit = new Orbit(100.0, 0.0, 100.0, 149_598_000.0);
        Position result = orbit.getPosition(25.0);
        assertEquals(0.0, result.x(), DELTA);
        assertEquals(100.0, result.y(), DELTA);
    }

    @Test
    void getPositionRemainsOnEllipticalTrajectory() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);
        for (int day = 0; day <= 100; day++) {
            Position position = orbit.getPosition(day);
            double x = position.x() - 60.0;
            double y = position.y();
            double result = Math.pow(x / 100.0, 2) + Math.pow(y / 80.0, 2);
            assertEquals(1.0, result, DELTA, "Invalid position at day " + day);
        }
    }

    @Test
    void getPhysicalDistanceKmAtAphelion() {
        Orbit orbit = new Orbit(100.0, 0.2, 100.0, 100_000_000.0);
        double result = orbit.getPhysicalDistanceKm(0.0);
        assertEquals(120_000_000.0, result, 1e-3);
    }

    @Test
    void getPhysicalDistanceKmAtPerihelion() {
        Orbit orbit = new Orbit(100.0, 0.2, 100.0, 100_000_000.0);
        double result = orbit.getPhysicalDistanceKm(50.0);
        assertEquals(80_000_000.0, result, 1e-3);
    }

    @Test
    void getPhysicalDistanceKmRemainsConstantForCircularOrbit() {
        Orbit orbit = new Orbit(100.0, 0.0, 100.0, 100_000_000.0);
        for (int day = 0; day <= 100; day++) {
            double result = orbit.getPhysicalDistanceKm(day);
            assertEquals(100_000_000.0, result, 1e-3);
        }
    }

    @Test
    void getPhysicalDistanceKmIsIndependentOfVisualScale() {
        Orbit firstOrbit = new Orbit(100.0, 0.2, 100.0, 100_000_000.0);
        Orbit secondOrbit = new Orbit(500.0, 0.2, 100.0, 100_000_000.0);
        double firstDistance = firstOrbit.getPhysicalDistanceKm(25.0);
        double secondDistance = secondOrbit.getPhysicalDistanceKm(25.0);
        assertEquals(firstDistance, secondDistance, 1e-3);
    }

    @Test
    void getOrbitalSpeedForCircularEarthLikeOrbit() {
        Orbit orbit = new Orbit(100.0, 0.0, 365.25, 149_598_000.0);
        double result = orbit.getOrbitalSpeed(0.0);
        assertEquals(29.78, result, 0.01);
    }

    @Test
    void getOrbitalSpeedIsHigherAtPerihelion() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);
        double aphelionSpeed = orbit.getOrbitalSpeed(0.0);
        double perihelionSpeed = orbit.getOrbitalSpeed(50.0);
        assertTrue(perihelionSpeed > aphelionSpeed);
    }

    @Test
    void getOrbitalSpeedRemainsConstantForCircularOrbit() {
        Orbit orbit = new Orbit(100.0, 0.0, 100.0, 149_598_000.0);
        double initialSpeed = orbit.getOrbitalSpeed(0.0);
        for (int day = 0; day <= 100; day++) {
            double result = orbit.getOrbitalSpeed(day);
            assertEquals(initialSpeed, result, DELTA);
        }
    }

    @Test
    void getOrbitalSpeedIsAlwaysPositiveAndFinite() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);
        for (int day = 0; day <= 100; day++) {
            double result = orbit.getOrbitalSpeed(day);
            assertTrue(Double.isFinite(result));
            assertTrue(result > 0.0);
        }
    }

    @Test
    void getOrbitalSpeedReturnsToInitialValueAfterFullOrbit() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);
        double initialSpeed = orbit.getOrbitalSpeed(0.0);
        double result = orbit.getOrbitalSpeed(100.0);
        assertEquals(initialSpeed, result, DELTA);
    }

    @Test
    void getOrbitCompletionPercentageAtInitialPosition() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);
        double result = orbit.getOrbitCompletionPercentage(0.0);
        assertEquals(0.0, result, DELTA);
    }

    @Test
    void getOrbitCompletionPercentageAfterQuarterOrbit() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);
        double result = orbit.getOrbitCompletionPercentage(25.0);
        assertEquals(25.0, result, DELTA);
    }

    @Test
    void getOrbitCompletionPercentageAfterHalfOrbit() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);
        double result = orbit.getOrbitCompletionPercentage(50.0);
        assertEquals(50.0, result, DELTA);
    }

    @Test
    void getOrbitCompletionPercentageAfterFullOrbit() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);
        double result = orbit.getOrbitCompletionPercentage(100.0);
        assertEquals(0.0, result, DELTA);
    }

    @Test
    void getOrbitCompletionPercentageAfterMultipleOrbits() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);
        double result = orbit.getOrbitCompletionPercentage(275.0);
        assertEquals(75.0, result, DELTA);
    }

    @Test
    void getOrbitCompletionPercentageRemainsWithinValidRange() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);
        for (int day = 0; day <= 500; day++) {
            double result = orbit.getOrbitCompletionPercentage(day);
            assertTrue(result >= 0.0 && result < 100.0);
        }
    }

    @Test
    void getCompletedOrbitsAtInitialPosition() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);
        int result = orbit.getCompletedOrbits(0.0);
        assertEquals(0, result);
    }

    @Test
    void getCompletedOrbitsJustBeforeFullOrbit() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);
        int result = orbit.getCompletedOrbits(99.99);
        assertEquals(0, result);
    }

    @Test
    void getCompletedOrbitsAfterFullOrbit() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);

        int result = orbit.getCompletedOrbits(100.0);

        assertEquals(1, result);
    }

    @Test
    void getCompletedOrbitsJustAfterFullOrbit() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);
        int result = orbit.getCompletedOrbits(100.01);
        assertEquals(1, result);
    }

    @Test
    void getCompletedOrbitsAfterMultiplePartialOrbits() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);
        int result = orbit.getCompletedOrbits(275.0);
        assertEquals(2, result);
    }

    @Test
    void getCompletedOrbitsAfterMultipleFullOrbits() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 149_598_000.0);
        int result = orbit.getCompletedOrbits(300.0);
        assertEquals(3, result);
    }

    // Edge cases

    @Test
    void constructorShouldAcceptEccentricityJustBelowOne() {
        assertDoesNotThrow(() -> new Orbit(100.0, Math.nextDown(1.0), 100.0, 100_000_000.0));
    }

    @Test
    void getOrbitCompletionPercentageJustBeforeFullOrbit() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertEquals(99.99, orbit.getOrbitCompletionPercentage(99.99), DELTA);
    }

    @Test
    void getOrbitCompletionPercentageJustAfterFullOrbit() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertEquals(0.01, orbit.getOrbitCompletionPercentage(100.01), DELTA);
    }

    @Test
    void getCompletedOrbitsAtRepresentableBoundary() {
        Orbit orbit = new Orbit(100.0, 0.6, 128.0, 100_000_000.0);
        assertEquals(0, orbit.getCompletedOrbits(Math.nextDown(128.0)));
        assertEquals(1, orbit.getCompletedOrbits(Math.nextUp(128.0)));
    }

    @Test
    void getPositionAfterThreeQuarterCircularOrbit() {
        Orbit orbit = new Orbit(100.0, 0.0, 100.0, 100_000_000.0);
        Position position = orbit.getPosition(75.0);
        assertEquals(0.0, position.x(), DELTA);
        assertEquals(-100.0, position.y(), DELTA);
    }

    @Test
    void getCompletedOrbitsForFractionalPeriod() {
        Orbit orbit = new Orbit(100.0, 0.6, 365.25, 100_000_000.0);
        assertEquals(2, orbit.getCompletedOrbits(730.5));
    }

    @Test
    void calculateMeanAnomalyAroundWrapBoundary() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertEquals(2.0 * Math.PI - Math.PI / 5000.0, orbit.calculateMeanAnomaly(49.99), DELTA);
        assertEquals(Math.PI / 5000.0, orbit.calculateMeanAnomaly(50.01), DELTA);
    }

    // Invalid inputs

    @Test
    void constructorShouldRejectNegativeSemiMajorAxis() {
        assertThrows(IllegalArgumentException.class, () ->
                new Orbit(-1.0, 0.6, 100.0, 100_000_000.0));
    }

    @Test
    void constructorShouldRejectZeroSemiMajorAxis() {
        assertThrows(IllegalArgumentException.class, () ->
                new Orbit(0.0, 0.6, 100.0, 100_000_000.0));
    }

    @Test
    void constructorShouldRejectNaNSemiMajorAxis() {
        assertThrows(IllegalArgumentException.class, () ->
                new Orbit(Double.NaN, 0.6, 100.0, 100_000_000.0));
    }

    @Test
    void constructorShouldRejectPositiveInfinitySemiMajorAxis() {
        assertThrows(IllegalArgumentException.class, () ->
                new Orbit(Double.POSITIVE_INFINITY, 0.6, 100.0, 100_000_000.0));
    }

    @Test
    void constructorShouldRejectNegativeInfinitySemiMajorAxis() {
        assertThrows(IllegalArgumentException.class, () ->
                new Orbit(Double.NEGATIVE_INFINITY, 0.6, 100.0, 100_000_000.0));
    }

    @Test
    void constructorShouldRejectNegativeEccentricity() {
        assertThrows(IllegalArgumentException.class, () ->
                new Orbit(100.0, -0.1, 100.0, 100_000_000.0));
    }

    @Test
    void constructorShouldRejectEqualToOneEccentricity() {
        assertThrows(IllegalArgumentException.class, () ->
                new Orbit(100.0, 1.0, 100.0, 100_000_000.0));
    }

    @Test
    void constructorShouldRejectGreaterThanOneEccentricity() {
        assertThrows(IllegalArgumentException.class, () ->
                new Orbit(100.0, 1.1, 100.0, 100_000_000.0));
    }

    @Test
    void constructorShouldRejectNaNEccentricity() {
        assertThrows(IllegalArgumentException.class, () ->
                new Orbit(100.0, Double.NaN, 100.0, 100_000_000.0));
    }

    @Test
    void constructorShouldRejectPositiveInfinityEccentricity() {
        assertThrows(IllegalArgumentException.class, () ->
                new Orbit(100.0, Double.POSITIVE_INFINITY, 100.0, 100_000_000.0));
    }

    @Test
    void constructorShouldRejectNegativeInfinityEccentricity() {
        assertThrows(IllegalArgumentException.class, () ->
                new Orbit(100.0, Double.NEGATIVE_INFINITY, 100.0, 100_000_000.0));
    }

    @Test
    void constructorShouldRejectNegativeOrbitalPeriod() {
        assertThrows(IllegalArgumentException.class, () ->
                new Orbit(100.0, 0.6, -1.0, 100_000_000.0));
    }

    @Test
    void constructorShouldRejectZeroOrbitalPeriod() {
        assertThrows(IllegalArgumentException.class, () ->
                new Orbit(100.0, 0.6, 0.0, 100_000_000.0));
    }

    @Test
    void constructorShouldRejectNaNOrbitalPeriod() {
        assertThrows(IllegalArgumentException.class, () ->
                new Orbit(100.0, 0.6, Double.NaN, 100_000_000.0));
    }

    @Test
    void constructorShouldRejectPositiveInfinityOrbitalPeriod() {
        assertThrows(IllegalArgumentException.class, () ->
                new Orbit(100.0, 0.6, Double.POSITIVE_INFINITY, 100_000_000.0));
    }

    @Test
    void constructorShouldRejectNegativeInfinityOrbitalPeriod() {
        assertThrows(IllegalArgumentException.class, () ->
                new Orbit(100.0, 0.6, Double.NEGATIVE_INFINITY, 100_000_000.0));
    }

    @Test
    void constructorShouldRejectNegativePhysicalSemiMajorAxis() {
        assertThrows(IllegalArgumentException.class, () ->
                new Orbit(100.0, 0.6, 100.0, -1.0));
    }

    @Test
    void constructorShouldRejectZeroPhysicalSemiMajorAxis() {
        assertThrows(IllegalArgumentException.class, () ->
                new Orbit(100.0, 0.6, 100.0, 0.0));
    }

    @Test
    void constructorShouldRejectNaNPhysicalSemiMajorAxis() {
        assertThrows(IllegalArgumentException.class, () ->
                new Orbit(100.0, 0.6, 100.0, Double.NaN));
    }

    @Test
    void constructorShouldRejectPositiveInfinityPhysicalSemiMajorAxis() {
        assertThrows(IllegalArgumentException.class, () ->
                new Orbit(100.0, 0.6, 100.0, Double.POSITIVE_INFINITY));
    }

    @Test
    void constructorShouldRejectNegativeInfinityPhysicalSemiMajorAxis() {
        assertThrows(IllegalArgumentException.class, () ->
                new Orbit(100.0, 0.6, 100.0, Double.NEGATIVE_INFINITY));
    }

    @Test
    void calculateMeanAnomalyShouldRejectNegativeElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.calculateMeanAnomaly(-1.0));
    }

    @Test
    void calculateMeanAnomalyShouldRejectNaNElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.calculateMeanAnomaly(Double.NaN));
    }

    @Test
    void calculateMeanAnomalyShouldRejectPositiveInfinityElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.calculateMeanAnomaly(Double.POSITIVE_INFINITY));
    }

    @Test
    void calculateMeanAnomalyShouldRejectNegativeInfinityElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.calculateMeanAnomaly(Double.NEGATIVE_INFINITY));
    }

    @Test
    void getPositionShouldRejectNegativeElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.getPosition(-1.0));
    }

    @Test
    void getPositionShouldRejectNaNElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.getPosition(Double.NaN));
    }

    @Test
    void getPositionShouldRejectPositiveInfinityElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.getPosition(Double.POSITIVE_INFINITY));
    }

    @Test
    void getPositionShouldRejectNegativeInfinityElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.getPosition(Double.NEGATIVE_INFINITY));
    }

    @Test
    void getPhysicalDistanceKmShouldRejectNegativeElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.getPhysicalDistanceKm(-1.0));
    }

    @Test
    void getPhysicalDistanceKmShouldRejectNaNElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.getPhysicalDistanceKm(Double.NaN));
    }

    @Test
    void getPhysicalDistanceKmShouldRejectPositiveInfinityElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.getPhysicalDistanceKm(Double.POSITIVE_INFINITY));
    }

    @Test
    void getPhysicalDistanceKmShouldRejectNegativeInfinityElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.getPhysicalDistanceKm(Double.NEGATIVE_INFINITY));
    }

    @Test
    void getOrbitalSpeedShouldRejectNegativeElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.getOrbitalSpeed(-1.0));
    }

    @Test
    void getOrbitalSpeedShouldRejectNaNElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.getOrbitalSpeed(Double.NaN));
    }

    @Test
    void getOrbitalSpeedShouldRejectPositiveInfinityElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.getOrbitalSpeed(Double.POSITIVE_INFINITY));
    }

    @Test
    void getOrbitalSpeedShouldRejectNegativeInfinityElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.getOrbitalSpeed(Double.NEGATIVE_INFINITY));
    }

    @Test
    void getOrbitCompletionPercentageShouldRejectNegativeElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.getOrbitCompletionPercentage(-1.0));
    }

    @Test
    void getOrbitCompletionPercentageShouldRejectNaNElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.getOrbitCompletionPercentage(Double.NaN));
    }

    @Test
    void getOrbitCompletionPercentageShouldRejectPositiveInfinityElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.getOrbitCompletionPercentage(Double.POSITIVE_INFINITY));
    }

    @Test
    void getOrbitCompletionPercentageShouldRejectNegativeInfinityElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.getOrbitCompletionPercentage(Double.NEGATIVE_INFINITY));
    }

    @Test
    void getCompletedOrbitsShouldRejectNegativeElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.getCompletedOrbits(-1.0));
    }

    @Test
    void getCompletedOrbitsShouldRejectNaNElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.getCompletedOrbits(Double.NaN));
    }

    @Test
    void getCompletedOrbitsShouldRejectPositiveInfinityElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.getCompletedOrbits(Double.POSITIVE_INFINITY));
    }

    @Test
    void getCompletedOrbitsShouldRejectNegativeInfinityElapsedDays() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertThrows(IllegalArgumentException.class, () -> orbit.getCompletedOrbits(Double.NEGATIVE_INFINITY));
    }

    // Numerical robustness and consistency

    @Test
    void getPositionShouldRemainStableAfterThousandsOfOrbits() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        Position initial = orbit.getPosition(25.0);
        Position later = orbit.getPosition(1_000_025.0);
        assertEquals(initial.x(), later.x(), 1e-6);
        assertEquals(initial.y(), later.y(), 1e-6);
    }

    @Test
    void visualPositionShouldBeConsistentWithPhysicalDistance() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        for (int day = 0; day <= 100; day++) {
            Position position = orbit.getPosition(day);
            assertEquals(orbit.getPhysicalDistanceKm(day),
                    Math.hypot(position.x(), position.y()) * 1_000_000.0, 1e-3, "Day " + day);
        }
    }

    @Test
    void getPositionShouldNotDependOnPreviousCalculations() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        Position first = orbit.getPosition(25.0);
        orbit.getPosition(75.0);
        Position second = orbit.getPosition(25.0);
        assertEquals(first.x(), second.x(), DELTA);
        assertEquals(first.y(), second.y(), DELTA);
    }

    @Test
    void highlyEccentricOrbitShouldSatisfyKeplersEquation() {
        double e = 0.999999;
        Orbit orbit = new Orbit(100.0, e, 100.0, 100_000_000.0);
        double b = orbit.getSemiMinorAxis();
        for (double day : new double[]{0.0, 25.0, 49.999, 50.0, 50.001, 75.0, 100.0}) {
            Position p = orbit.getPosition(day);
            assertTrue(Double.isFinite(p.x()) && Double.isFinite(p.y()), "Day " + day);
            double E = Math.atan2(-p.y() / b, e - p.x() / 100.0);
            double M = Math.PI + 2.0 * Math.PI * day / 100.0;
            double residual = Math.IEEEremainder(E - e * Math.sin(E) - M, 2.0 * Math.PI);
            assertEquals(0.0, residual, 1e-9, "Kepler residual at day " + day);
        }
    }

    @Test
    void angularSpeedUnitsShouldBeConsistent() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        assertEquals(Math.toRadians(orbit.getMeanAngularSpeedDegrees()), orbit.getMeanAngularSpeedRadians(), DELTA);
    }

    @Test
    void orbitalSpeedShouldConserveSpecificAngularMomentumAtApsides() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        double aphelion = orbit.getPhysicalDistanceKm(0.0) * orbit.getOrbitalSpeed(0.0);
        double perihelion = orbit.getPhysicalDistanceKm(50.0) * orbit.getOrbitalSpeed(50.0);
        assertEquals(1.0, perihelion / aphelion, DELTA);
    }

    @Test
    void meanAnomalyShouldRemainInRangeOverManyOrbits() {
        Orbit orbit = new Orbit(100.0, 0.6, 100.0, 100_000_000.0);
        for (int i = 0; i <= 10000; i += 17) {
            double anomaly = orbit.calculateMeanAnomaly(i * 100.0 + 25.0);
            assertTrue(anomaly >= 0.0 && anomaly < 2.0 * Math.PI);
            assertEquals(1.5 * Math.PI, anomaly, 1e-8);
        }
    }
}