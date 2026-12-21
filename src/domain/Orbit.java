package domain;

public class Orbit {

    private final double semiMajorAxis;
    private final double eccentricity;
    private final double orbitalPeriod;

    public Orbit(double semiMajorAxis,
                 double eccentricity,
                 double orbitalPeriod) {

        this.semiMajorAxis = semiMajorAxis;
        this.eccentricity = eccentricity;
        this.orbitalPeriod = orbitalPeriod;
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
}
