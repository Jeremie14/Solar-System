package domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SimulatorTest {

    private static final double DELTA = 1e-9;

    private Simulator createRunningSimulator() {
        Simulator simulator = new Simulator();
        simulator.start();
        return simulator;
    }

    @Test
    void constructorShouldInitializeElapsedDaysToZero() {
        Simulator simulator = new Simulator();
        assertEquals(0.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void constructorShouldInitializeAccelerationToOne() {
        Simulator simulator = new Simulator();
        assertEquals(1, simulator.getAcceleration());
    }

    @Test
    void constructorShouldInitializeSimulationAsStopped() {
        Simulator simulator = new Simulator();
        assertFalse(simulator.isRunning());
    }

    @Test
    void startShouldSetRunningToTrue() {
        Simulator simulator = new Simulator();
        simulator.start();
        assertTrue(simulator.isRunning());
    }

    @Test
    void startShouldPreserveElapsedDays() {
        Simulator simulator = createRunningSimulator();
        simulator.update(10.0);
        simulator.stop();
        simulator.start();
        assertEquals(10.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void startShouldPreserveAcceleration() {
        Simulator simulator = new Simulator();
        simulator.setAcceleration(10);
        simulator.start();
        assertEquals(10, simulator.getAcceleration());
    }

    @Test
    void stopShouldSetRunningToFalse() {
        Simulator simulator = createRunningSimulator();
        simulator.stop();
        assertFalse(simulator.isRunning());
    }

    @Test
    void stopShouldPreserveElapsedDays() {
        Simulator simulator = createRunningSimulator();
        simulator.update(15.0);
        simulator.stop();
        assertEquals(15.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void stopShouldPreserveAcceleration() {
        Simulator simulator = createRunningSimulator();
        simulator.setAcceleration(20);
        simulator.stop();
        assertEquals(20, simulator.getAcceleration());
    }

    @Test
    void restartShouldResetElapsedDays() {
        Simulator simulator = createRunningSimulator();
        simulator.update(100.0);
        simulator.restart();
        assertEquals(0.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void restartShouldStopSimulation() {
        Simulator simulator = createRunningSimulator();
        simulator.restart();
        assertFalse(simulator.isRunning());
    }

    @Test
    void restartShouldPreserveAcceleration() {
        Simulator simulator = createRunningSimulator();
        simulator.setAcceleration(25);
        simulator.restart();
        assertEquals(25, simulator.getAcceleration());
    }

    @Test
    void updateShouldAdvanceElapsedDaysAtDefaultAcceleration() {
        Simulator simulator = createRunningSimulator();
        simulator.update(5.0);
        assertEquals(5.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void updateShouldAdvanceElapsedDaysAtAccelerationTwo() {
        Simulator simulator = createRunningSimulator();
        simulator.setAcceleration(2);
        simulator.update(5.0);
        assertEquals(10.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void updateShouldAdvanceElapsedDaysAtAccelerationTen() {
        Simulator simulator = createRunningSimulator();
        simulator.setAcceleration(10);
        simulator.update(5.0);
        assertEquals(50.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void updateShouldAccumulateElapsedDays() {
        Simulator simulator = createRunningSimulator();
        simulator.update(5.0);
        simulator.update(10.0);
        simulator.update(15.0);
        assertEquals(30.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void updateShouldNotAdvanceTimeWhenStopped() {
        Simulator simulator = new Simulator();
        simulator.update(10.0);
        assertEquals(0.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void setAccelerationShouldUpdateAcceleration() {
        Simulator simulator = new Simulator();
        simulator.setAcceleration(50);
        assertEquals(50, simulator.getAcceleration());
    }

    @Test
    void setAccelerationShouldWorkWhileRunning() {
        Simulator simulator = createRunningSimulator();
        simulator.setAcceleration(20);
        assertEquals(20, simulator.getAcceleration());
    }

    @Test
    void setAccelerationShouldNotModifyElapsedDays() {
        Simulator simulator = createRunningSimulator();
        simulator.update(10.0);
        simulator.setAcceleration(50);
        assertEquals(10.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void getElapsedDaysShouldReturnCurrentElapsedDays() {
        Simulator simulator = createRunningSimulator();
        simulator.update(25.0);
        assertEquals(25.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void getAccelerationShouldReturnCurrentAcceleration() {
        Simulator simulator = new Simulator();
        simulator.setAcceleration(75);
        assertEquals(75, simulator.getAcceleration());
    }

    @Test
    void isRunningShouldReflectSimulationState() {
        Simulator simulator = new Simulator();
        assertFalse(simulator.isRunning());
        simulator.start();
        assertTrue(simulator.isRunning());
        simulator.stop();
        assertFalse(simulator.isRunning());
    }


    @Test
    void startShouldSupportRepeatedCalls() {
        Simulator simulator = new Simulator();
        simulator.start();
        simulator.start();
        assertTrue(simulator.isRunning());
    }

    @Test
    void startShouldNotResetElapsedDaysWhenAlreadyRunning() {
        Simulator simulator = createRunningSimulator();
        simulator.update(10.0);
        simulator.start();
        assertEquals(10.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void stopShouldSupportRepeatedCalls() {
        Simulator simulator = createRunningSimulator();
        simulator.stop();
        simulator.stop();
        assertFalse(simulator.isRunning());
    }

    @Test
    void stopShouldWorkBeforeFirstStart() {
        Simulator simulator = new Simulator();
        simulator.stop();
        assertFalse(simulator.isRunning());
        assertEquals(0.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void restartShouldWorkBeforeFirstStart() {
        Simulator simulator = new Simulator();
        simulator.restart();
        assertFalse(simulator.isRunning());
        assertEquals(0.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void restartShouldSupportRepeatedCalls() {
        Simulator simulator = createRunningSimulator();
        simulator.update(100.0);
        simulator.restart();
        simulator.restart();
        assertFalse(simulator.isRunning());
        assertEquals(0.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void restartShouldWorkWhenAlreadyStopped() {
        Simulator simulator = createRunningSimulator();
        simulator.update(100.0);
        simulator.stop();
        simulator.restart();
        assertEquals(0.0, simulator.getElapsedDays(), DELTA);
        assertFalse(simulator.isRunning());
    }

    @Test
    void updateShouldAcceptZeroDeltaTime() {
        Simulator simulator = createRunningSimulator();
        simulator.update(10.0);
        simulator.update(0.0);
        assertEquals(10.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void updateShouldAcceptNegativeZero() {
        Simulator simulator = createRunningSimulator();
        simulator.update(-0.0);
        assertEquals(0.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void updateShouldSupportFractionalDeltaTime() {
        Simulator simulator = createRunningSimulator();
        simulator.update(0.125);
        assertEquals(0.125, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void updateShouldSupportVerySmallDeltaTime() {
        Simulator simulator = createRunningSimulator();
        simulator.update(1e-12);
        assertEquals(1e-12, simulator.getElapsedDays(), 1e-18);
    }

    @Test
    void updateShouldSupportLargeDeltaTime() {
        Simulator simulator = createRunningSimulator();
        simulator.update(1e12);
        assertEquals(1e12, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void setAccelerationShouldAcceptMinimumAcceleration() {
        Simulator simulator = new Simulator();
        simulator.setAcceleration(1);
        assertEquals(1, simulator.getAcceleration());
    }

    @Test
    void setAccelerationShouldAcceptMaximumAcceleration() {
        Simulator simulator = new Simulator();
        simulator.setAcceleration(100);
        assertEquals(100, simulator.getAcceleration());
    }

    @Test
    void setAccelerationShouldAcceptEveryValidAcceleration() {
        Simulator simulator = new Simulator();
        for (int acceleration = 1; acceleration <= 100; acceleration++) {
            simulator.setAcceleration(acceleration);
            assertEquals(acceleration, simulator.getAcceleration());
        }
    }

    @Test
    void setAccelerationShouldSupportRepeatedValues() {
        Simulator simulator = new Simulator();
        simulator.setAcceleration(50);
        simulator.setAcceleration(50);
        assertEquals(50, simulator.getAcceleration());
    }

    @Test
    void updateShouldWorkAtMaximumAcceleration() {
        Simulator simulator = createRunningSimulator();
        simulator.setAcceleration(100);
        simulator.update(1.0);
        assertEquals(100.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void getElapsedDaysShouldReturnZeroAfterRestart() {
        Simulator simulator = createRunningSimulator();
        simulator.update(50.0);
        simulator.restart();
        assertEquals(0.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void getAccelerationShouldReturnBoundaryValues() {
        Simulator simulator = new Simulator();
        simulator.setAcceleration(100);
        assertEquals(100, simulator.getAcceleration());
        simulator.setAcceleration(1);
        assertEquals(1, simulator.getAcceleration());
    }

    @Test
    void isRunningShouldReturnFalseAfterRestart() {
        Simulator simulator = createRunningSimulator();
        simulator.restart();
        assertFalse(simulator.isRunning());
    }

    @Test
    void setAccelerationShouldRejectZero() {
        Simulator simulator = new Simulator();
        assertThrows(IllegalArgumentException.class, () -> simulator.setAcceleration(0));
    }

    @Test
    void setAccelerationShouldRejectNegativeValue() {
        Simulator simulator = new Simulator();
        assertThrows(IllegalArgumentException.class, () -> simulator.setAcceleration(-1));
    }

    @Test
    void setAccelerationShouldRejectValueAboveMaximum() {
        Simulator simulator = new Simulator();
        assertThrows(IllegalArgumentException.class, () -> simulator.setAcceleration(101));
    }

    @Test
    void setAccelerationShouldRejectIntegerMinimum() {
        Simulator simulator = new Simulator();
        assertThrows(IllegalArgumentException.class, () -> simulator.setAcceleration(Integer.MIN_VALUE));
    }

    @Test
    void setAccelerationShouldRejectIntegerMaximum() {
        Simulator simulator = new Simulator();
        assertThrows(IllegalArgumentException.class, () -> simulator.setAcceleration(Integer.MAX_VALUE));
    }

    @Test
    void setAccelerationShouldPreservePreviousValueAfterException() {
        Simulator simulator = new Simulator();
        simulator.setAcceleration(25);
        assertThrows(IllegalArgumentException.class, () -> simulator.setAcceleration(101));
        assertEquals(25, simulator.getAcceleration());
    }

    @Test
    void setAccelerationShouldPreserveRunningStateAfterException() {
        Simulator simulator = createRunningSimulator();
        assertThrows(IllegalArgumentException.class, () -> simulator.setAcceleration(0));
        assertTrue(simulator.isRunning());
    }

    @Test
    void setAccelerationShouldPreserveElapsedDaysAfterException() {
        Simulator simulator = createRunningSimulator();
        simulator.update(10.0);
        assertThrows(IllegalArgumentException.class, () -> simulator.setAcceleration(-1));
        assertEquals(10.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void updateShouldRejectNegativeDeltaTime() {
        Simulator simulator = createRunningSimulator();
        assertThrows(IllegalArgumentException.class, () -> simulator.update(-1.0));
    }

    @Test
    void updateShouldRejectNaNDeltaTime() {
        Simulator simulator = createRunningSimulator();
        assertThrows(IllegalArgumentException.class, () -> simulator.update(Double.NaN));
    }

    @Test
    void updateShouldRejectPositiveInfiniteDeltaTime() {
        Simulator simulator = createRunningSimulator();
        assertThrows(IllegalArgumentException.class, () -> simulator.update(Double.POSITIVE_INFINITY));
    }

    @Test
    void updateShouldRejectNegativeInfiniteDeltaTime() {
        Simulator simulator = createRunningSimulator();
        assertThrows(IllegalArgumentException.class, () -> simulator.update(Double.NEGATIVE_INFINITY));
    }

    @Test
    void updateShouldRejectNegativeDeltaTimeWhenStopped() {
        Simulator simulator = new Simulator();
        assertThrows(IllegalArgumentException.class, () -> simulator.update(-1.0));
    }

    @Test
    void updateShouldRejectNaNDeltaTimeWhenStopped() {
        Simulator simulator = new Simulator();
        assertThrows(IllegalArgumentException.class, () -> simulator.update(Double.NaN));
    }

    @Test
    void updateShouldRejectPositiveInfiniteDeltaTimeWhenStopped() {
        Simulator simulator = new Simulator();
        assertThrows(IllegalArgumentException.class, () -> simulator.update(Double.POSITIVE_INFINITY));
    }

    @Test
    void updateShouldRejectNegativeInfiniteDeltaTimeWhenStopped() {
        Simulator simulator = new Simulator();
        assertThrows(IllegalArgumentException.class, () -> simulator.update(Double.NEGATIVE_INFINITY));
    }

    @Test
    void updateShouldPreserveElapsedDaysAfterInvalidDeltaTime() {
        Simulator simulator = createRunningSimulator();
        simulator.update(10.0);
        assertThrows(IllegalArgumentException.class, () -> simulator.update(-5.0));
        assertEquals(10.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void updateShouldPreserveElapsedDaysAfterNaNInput() {
        Simulator simulator = createRunningSimulator();
        simulator.update(10.0);
        assertThrows(IllegalArgumentException.class, () -> simulator.update(Double.NaN));
        assertEquals(10.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void updateShouldPreserveElapsedDaysAfterInfiniteInput() {
        Simulator simulator = createRunningSimulator();
        simulator.update(10.0);
        assertThrows(IllegalArgumentException.class, () -> simulator.update(Double.POSITIVE_INFINITY));
        assertEquals(10.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void updateShouldPreserveAccelerationAfterException() {
        Simulator simulator = createRunningSimulator();
        simulator.setAcceleration(50);
        assertThrows(IllegalArgumentException.class, () -> simulator.update(-1.0));
        assertEquals(50, simulator.getAcceleration());
    }

    @Test
    void updateShouldPreserveRunningStateAfterException() {
        Simulator simulator = createRunningSimulator();
        assertThrows(IllegalArgumentException.class, () -> simulator.update(Double.NaN));
        assertTrue(simulator.isRunning());
    }

    @Test
    void updateShouldRejectMultiplicationOverflow() {
        Simulator simulator = createRunningSimulator();
        simulator.setAcceleration(100);
        assertThrows(ArithmeticException.class, () -> simulator.update(Double.MAX_VALUE));
    }

    @Test
    void updateShouldRejectAdditionOverflow() {
        Simulator simulator = createRunningSimulator();
        simulator.update(Double.MAX_VALUE);
        assertThrows(ArithmeticException.class, () -> simulator.update(Double.MAX_VALUE));
    }

    @Test
    void updateShouldPreserveElapsedDaysAfterMultiplicationOverflow() {
        Simulator simulator = createRunningSimulator();
        simulator.update(10.0);
        simulator.setAcceleration(100);
        assertThrows(ArithmeticException.class, () -> simulator.update(Double.MAX_VALUE));
        assertEquals(10.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void updateShouldPreserveElapsedDaysAfterAdditionOverflow() {
        Simulator simulator = createRunningSimulator();
        simulator.update(Double.MAX_VALUE);
        assertThrows(ArithmeticException.class, () -> simulator.update(Double.MAX_VALUE));
        assertEquals(Double.MAX_VALUE, simulator.getElapsedDays());
    }

    @Test
    void updateShouldAccumulateSmallTimeStepsAccurately() {
        Simulator simulator = createRunningSimulator();
        for (int i = 0; i < 1000; i++) {
            simulator.update(0.001);
        }
        assertEquals(1.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void updateShouldAccumulateFractionalTimeStepsAccurately() {
        Simulator simulator = createRunningSimulator();
        for (int i = 0; i < 10000; i++) {
            simulator.update(0.1);
        }
        assertEquals(1000.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void updateShouldRemainAccurateAtMaximumAcceleration() {
        Simulator simulator = createRunningSimulator();
        simulator.setAcceleration(100);
        for (int i = 0; i < 10000; i++) {
            simulator.update(0.01);
        }
        assertEquals(10000.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void updateShouldSupportLongRunningSimulation() {
        Simulator simulator = createRunningSimulator();
        for (int i = 0; i < 100000; i++) {
            simulator.update(1.0);
        }
        assertEquals(100000.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void updateShouldSupportVariableTimeSteps() {
        Simulator simulator = createRunningSimulator();
        simulator.update(0.1);
        simulator.update(0.25);
        simulator.update(1.5);
        simulator.update(2.15);
        assertEquals(4.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void updateShouldBeIndependentOfTimeStepSubdivision() {
        Simulator first = createRunningSimulator();
        Simulator second = createRunningSimulator();
        first.update(100.0);
        for (int i = 0; i < 1000; i++) {
            second.update(0.1);
        }
        assertEquals(first.getElapsedDays(), second.getElapsedDays(), DELTA);
    }

    @Test
    void updateShouldBeProportionalToAcceleration() {
        Simulator first = createRunningSimulator();
        Simulator second = createRunningSimulator();
        first.setAcceleration(1);
        second.setAcceleration(10);
        first.update(25.0);
        second.update(25.0);
        assertEquals(first.getElapsedDays() * 10.0, second.getElapsedDays(), DELTA);
    }

    @Test
    void updateShouldBeProportionalToDeltaTime() {
        Simulator first = createRunningSimulator();
        Simulator second = createRunningSimulator();
        first.update(10.0);
        second.update(20.0);
        assertEquals(first.getElapsedDays() * 2.0, second.getElapsedDays(), DELTA);
    }

    @Test
    void updateShouldHandleAccelerationChangesCorrectly() {
        Simulator simulator = createRunningSimulator();
        simulator.setAcceleration(1);
        simulator.update(10.0);
        simulator.setAcceleration(5);
        simulator.update(10.0);
        simulator.setAcceleration(100);
        simulator.update(10.0);
        assertEquals(1060.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void updateShouldNeverDecreaseElapsedDaysForValidInputs() {
        Simulator simulator = createRunningSimulator();
        for (int i = 0; i < 1000; i++) {
            double previousElapsedDays = simulator.getElapsedDays();
            simulator.update(0.01);
            assertTrue(simulator.getElapsedDays() >= previousElapsedDays);
        }
    }

    @Test
    void updateShouldMaintainFiniteElapsedDaysForOrdinaryInputs() {
        Simulator simulator = createRunningSimulator();
        simulator.setAcceleration(100);
        for (int i = 0; i < 10000; i++) {
            simulator.update(0.016);
            assertTrue(Double.isFinite(simulator.getElapsedDays()));
        }
    }

    @Test
    void updateShouldRemainAccurateAtSixtyUpdatesPerSecond() {
        Simulator simulator = createRunningSimulator();
        for (int i = 0; i < 6000; i++) {
            simulator.update(1.0 / 60.0);
        }
        assertEquals(100.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void updateShouldNotModifyAcceleration() {
        Simulator simulator = createRunningSimulator();
        simulator.setAcceleration(25);
        for (int i = 0; i < 1000; i++) {
            simulator.update(0.1);
        }
        assertEquals(25, simulator.getAcceleration());
    }

    @Test
    void updateShouldNotModifyRunningState() {
        Simulator simulator = createRunningSimulator();
        for (int i = 0; i < 1000; i++) {
            simulator.update(0.1);
            assertTrue(simulator.isRunning());
        }
    }

    @Test
    void startShouldNotAccumulateTimeWithoutUpdates() {
        Simulator simulator = new Simulator();
        for (int i = 0; i < 1000; i++) {
            simulator.start();
        }
        assertEquals(0.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void stopShouldPreventTimeAccumulationAcrossManyUpdates() {
        Simulator simulator = createRunningSimulator();
        simulator.update(10.0);
        simulator.stop();
        for (int i = 0; i < 10000; i++) {
            simulator.update(1.0);
        }
        assertEquals(10.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void restartShouldResetElapsedDaysAcrossManyCycles() {
        Simulator simulator = new Simulator();
        for (int i = 0; i < 1000; i++) {
            simulator.start();
            simulator.update(100.0);
            simulator.restart();
            assertEquals(0.0, simulator.getElapsedDays(), DELTA);
            assertFalse(simulator.isRunning());
        }
    }

    @Test
    void restartShouldAllowSimulationToResumeFromZero() {
        Simulator simulator = createRunningSimulator();
        simulator.update(100.0);
        simulator.restart();
        simulator.start();
        simulator.update(5.0);
        assertEquals(5.0, simulator.getElapsedDays(), DELTA);
    }

    @Test
    void restartShouldPreserveAccelerationAcrossManyCycles() {
        Simulator simulator = new Simulator();
        simulator.setAcceleration(50);
        for (int i = 0; i < 1000; i++) {
            simulator.start();
            simulator.update(1.0);
            simulator.restart();
            assertEquals(50, simulator.getAcceleration());
        }
    }

    @Test
    void setAccelerationShouldRemainConsistentAcrossManyChanges() {
        Simulator simulator = new Simulator();
        for (int i = 0; i < 1000; i++) {
            int acceleration = (i % 100) + 1;
            simulator.setAcceleration(acceleration);
            assertEquals(acceleration, simulator.getAcceleration());
        }
    }

    @Test
    void setAccelerationShouldNotChangeRunningState() {
        Simulator simulator = createRunningSimulator();
        for (int acceleration = 1; acceleration <= 100; acceleration++) {
            simulator.setAcceleration(acceleration);
            assertTrue(simulator.isRunning());
        }
        simulator.stop();
        for (int acceleration = 1; acceleration <= 100; acceleration++) {
            simulator.setAcceleration(acceleration);
            assertFalse(simulator.isRunning());
        }
    }

    @Test
    void getElapsedDaysShouldNotModifySimulationState() {
        Simulator simulator = createRunningSimulator();
        simulator.setAcceleration(10);
        simulator.update(5.0);
        for (int i = 0; i < 1000; i++) {
            assertEquals(50.0, simulator.getElapsedDays(), DELTA);
        }
        assertEquals(10, simulator.getAcceleration());
        assertTrue(simulator.isRunning());
    }

    @Test
    void getAccelerationShouldNotModifySimulationState() {
        Simulator simulator = createRunningSimulator();
        simulator.setAcceleration(10);
        simulator.update(5.0);
        for (int i = 0; i < 1000; i++) {
            assertEquals(10, simulator.getAcceleration());
        }
        assertEquals(50.0, simulator.getElapsedDays(), DELTA);
        assertTrue(simulator.isRunning());
    }

    @Test
    void isRunningShouldNotModifySimulationState() {
        Simulator simulator = createRunningSimulator();
        simulator.setAcceleration(10);
        simulator.update(5.0);
        for (int i = 0; i < 1000; i++) {
            assertTrue(simulator.isRunning());
        }
        assertEquals(50.0, simulator.getElapsedDays(), DELTA);
        assertEquals(10, simulator.getAcceleration());
    }

    @Test
    void simulationShouldRemainConsistentAcrossStartStopCycles() {
        Simulator simulator = new Simulator();
        for (int i = 0; i < 1000; i++) {
            simulator.start();
            simulator.update(1.0);
            simulator.stop();
            simulator.update(1.0);
        }
        assertEquals(1000.0, simulator.getElapsedDays(), DELTA);
        assertFalse(simulator.isRunning());
    }

    @Test
    void simulatorInstancesShouldRemainIndependent() {
        Simulator first = new Simulator();
        Simulator second = new Simulator();
        first.start();
        first.setAcceleration(10);
        first.update(5.0);
        assertEquals(50.0, first.getElapsedDays(), DELTA);
        assertEquals(0.0, second.getElapsedDays(), DELTA);
        assertEquals(1, second.getAcceleration());
        assertFalse(second.isRunning());
    }

    @Test
    void simulationShouldHandleCompleteLifecycleCorrectly() {
        Simulator simulator = new Simulator();
        simulator.setAcceleration(2);
        simulator.start();
        simulator.update(10.0);
        simulator.stop();
        simulator.update(50.0);
        assertEquals(20.0, simulator.getElapsedDays(), DELTA);

        simulator.setAcceleration(5);
        simulator.start();
        simulator.update(10.0);
        assertEquals(70.0, simulator.getElapsedDays(), DELTA);

        simulator.restart();
        assertEquals(0.0, simulator.getElapsedDays(), DELTA);
        assertEquals(5, simulator.getAcceleration());
        assertFalse(simulator.isRunning());

        simulator.start();
        simulator.update(2.0);
        assertEquals(10.0, simulator.getElapsedDays(), DELTA);
        assertTrue(simulator.isRunning());
    }
}