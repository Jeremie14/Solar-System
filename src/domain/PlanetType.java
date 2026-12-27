package domain;

public enum PlanetType {
    TERRESTRIAL("Terrestrial planet"),
    GAS_GIANT("Gas giant"),
    ICE_GIANT("Ice giant"),
    STAR("Star");

    private final String displayName;

    PlanetType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
