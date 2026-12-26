package domain;

public class Orbit {

    private final double semiMajorAxis;
    private final double eccentricity;
    private final double orbitalPeriod;

    private final double physicalSemiMajorAxisKm;
    private static final double SUN_GRAVITATIONAL_PARAMETER = 1.32712440018e11;

    public Orbit(
            double semiMajorAxis,
            double eccentricity,
            double orbitalPeriod,
            double physicalSemiMajorAxisKm) {

        this.semiMajorAxis = semiMajorAxis;
        this.eccentricity = eccentricity;
        this.orbitalPeriod = orbitalPeriod;
        this.physicalSemiMajorAxisKm = physicalSemiMajorAxisKm;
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
        return semiMajorAxis *
                Math.sqrt(1 - eccentricity * eccentricity);
    }

    public double getFocalOffset() {
        return semiMajorAxis * eccentricity;
    }

    public double getMeanAngularSpeedDegrees() {
        return 360.0 / orbitalPeriod;
    }

    public double getMeanAngularSpeedRadians() {
        return 2.0 * Math.PI / orbitalPeriod;
    }

    public double calculateMeanAnomaly(double elapsedDays) {
        double initialMeanAnomaly = Math.PI;
        double meanAngularMotion = 2.0 * Math.PI / orbitalPeriod;
        double meanAnomaly = initialMeanAnomaly + meanAngularMotion * elapsedDays;

        return meanAnomaly % (2.0 * Math.PI);
    }

    private double calculateEccentricAnomaly(double meanAnomaly) {
        double eccentricAnomaly = meanAnomaly;
        for (int i = 0; i < 50; i++) {
            double f = eccentricAnomaly - eccentricity * Math.sin(eccentricAnomaly) - meanAnomaly;
            double derivative = 1.0 - eccentricity * Math.cos(eccentricAnomaly);
            double correction = f / derivative;
            eccentricAnomaly -= correction;
            if (Math.abs(correction) < 1e-10) {
                break;
            }
        }

        return eccentricAnomaly;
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
        return physicalSemiMajorAxisKm * (1 - eccentricity * Math.cos(eccentricAnomaly));
    }
    public double getOrbitalSpeed(double elapsedDays) {
        double r = getPhysicalDistanceKm(elapsedDays);
        return Math.sqrt(SUN_GRAVITATIONAL_PARAMETER * (2.0 / r - 1.0 / physicalSemiMajorAxisKm));
    }

    public double getOrbitCompletionPercentage(double elapsedDays) {
        return ((elapsedDays % orbitalPeriod) / orbitalPeriod) * 100.0;
    }

    public int getCompletedOrbits(double elapsedDays) {
        return (int) (elapsedDays / orbitalPeriod);
    }
}
