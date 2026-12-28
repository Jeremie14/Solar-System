package domain;

public class Orbit {

    private final double semiMajorAxis;
    private final double eccentricity;
    private final double orbitalPeriod;
    private final double physicalSemiMajorAxisKm;

    private static final double SUN_GRAVITATIONAL_PARAMETER = 1.32712440018e11;
    private static final double TWO_PI = 2.0 * Math.PI;
    private static final double KEPLER_TOLERANCE = 1e-12;
    private static final int MAX_ITERATIONS = 100;

    public Orbit(double semiMajorAxis, double eccentricity,
                 double orbitalPeriod, double physicalSemiMajorAxisKm) {
        if (!Double.isFinite(semiMajorAxis) || semiMajorAxis <= 0.0) {
            throw new IllegalArgumentException("Semi-major axis must be positive and finite");
        }
        if (!Double.isFinite(eccentricity) || eccentricity < 0.0 || eccentricity >= 1.0) {
            throw new IllegalArgumentException("Eccentricity must be in [0, 1)");
        }
        if (!Double.isFinite(orbitalPeriod) || orbitalPeriod <= 0.0) {
            throw new IllegalArgumentException("Orbital period must be positive and finite");
        }
        if (!Double.isFinite(physicalSemiMajorAxisKm) || physicalSemiMajorAxisKm <= 0.0) {
            throw new IllegalArgumentException("Physical semi-major axis must be positive and finite");
        }
        this.semiMajorAxis = semiMajorAxis;
        this.eccentricity = eccentricity;
        this.orbitalPeriod = orbitalPeriod;
        this.physicalSemiMajorAxisKm = physicalSemiMajorAxisKm;
    }

    private void validateElapsedDays(double elapsedDays) {
        if (!Double.isFinite(elapsedDays) || elapsedDays < 0.0) {
            throw new IllegalArgumentException("Elapsed days must be non-negative and finite");
        }
    }

    public double getSemiMajorAxis() {
        return semiMajorAxis;
    }

    public double getEccentricity() {
        return eccentricity;
    }

    public double getOrbitalPeriod() {
        return orbitalPeriod;
    }

    public double getSemiMinorAxis() {
        return semiMajorAxis * Math.sqrt((1.0 - eccentricity) * (1.0 + eccentricity));
    }

    public double getFocalOffset() {
        return semiMajorAxis * eccentricity;
    }

    public double getMeanAngularSpeedDegrees() {
        return 360.0 / orbitalPeriod;
    }

    public double getMeanAngularSpeedRadians() {
        return TWO_PI / orbitalPeriod;
    }

    public double calculateMeanAnomaly(double elapsedDays) {
        validateElapsedDays(elapsedDays);
        double orbitalProgress = (elapsedDays % orbitalPeriod) / orbitalPeriod;
        double meanAnomaly = Math.PI + TWO_PI * orbitalProgress;
        return meanAnomaly % TWO_PI;
    }

    private double calculateEccentricAnomaly(double meanAnomaly) {
        if (eccentricity == 0.0 || meanAnomaly == 0.0 || meanAnomaly == Math.PI) {
            return meanAnomaly;
        }
        double lowerBound = 0.0;
        double upperBound = TWO_PI;
        double eccentricAnomaly = eccentricity < 0.8 ? meanAnomaly : Math.PI;

        for (int i = 0; i < MAX_ITERATIONS; i++) {
            double f = eccentricAnomaly - eccentricity * Math.sin(eccentricAnomaly) - meanAnomaly;
            if (f == 0.0) {
                return eccentricAnomaly;
            }
            if (f > 0.0) {
                upperBound = eccentricAnomaly;
            } else {
                lowerBound = eccentricAnomaly;
            }
            double derivative = 1.0 - eccentricity * Math.cos(eccentricAnomaly);
            double nextAnomaly = eccentricAnomaly - f / derivative;

            if (!Double.isFinite(nextAnomaly)
                    || nextAnomaly <= lowerBound || nextAnomaly >= upperBound) {
                nextAnomaly = lowerBound + (upperBound - lowerBound) / 2.0;
            }

            if (Math.abs(nextAnomaly - eccentricAnomaly) <= KEPLER_TOLERANCE) {
                double residual = nextAnomaly
                        - eccentricity * Math.sin(nextAnomaly) - meanAnomaly;
                if (Math.abs(residual) <= KEPLER_TOLERANCE) {
                    return nextAnomaly;
                }
            }
            eccentricAnomaly = nextAnomaly;
        }
        throw new IllegalStateException("Kepler equation solver failed to converge");
    }

    public Position getPosition(double elapsedDays) {
        double meanAnomaly = calculateMeanAnomaly(elapsedDays);
        double eccentricAnomaly = calculateEccentricAnomaly(meanAnomaly);
        double x = semiMajorAxis * (eccentricity - Math.cos(eccentricAnomaly));
        double y = -getSemiMinorAxis() * Math.sin(eccentricAnomaly);
        return new Position(x, y);
    }

    public double getPhysicalDistanceKm(double elapsedDays) {
        double meanAnomaly = calculateMeanAnomaly(elapsedDays);
        double eccentricAnomaly = calculateEccentricAnomaly(meanAnomaly);
        return physicalSemiMajorAxisKm * (1.0 - eccentricity * Math.cos(eccentricAnomaly));
    }

    public double getOrbitalSpeed(double elapsedDays) {
        double r = getPhysicalDistanceKm(elapsedDays);
        return Math.sqrt(SUN_GRAVITATIONAL_PARAMETER * (2.0 / r - 1.0 / physicalSemiMajorAxisKm));
    }

    public double getOrbitCompletionPercentage(double elapsedDays) {
        validateElapsedDays(elapsedDays);
        return ((elapsedDays % orbitalPeriod) / orbitalPeriod) * 100.0;
    }

    public int getCompletedOrbits(double elapsedDays) {
        validateElapsedDays(elapsedDays);
        double completedOrbits = elapsedDays / orbitalPeriod;
        if (completedOrbits >= (double) Integer.MAX_VALUE + 1.0) {
            throw new ArithmeticException("Completed orbits exceed integer capacity");
        }
        return (int) completedOrbits;
    }
}
