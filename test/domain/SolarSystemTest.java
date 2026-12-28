package domain;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import static org.junit.jupiter.api.Assertions.*;

class SolarSystemTest {

    // ==================================================
    // NORMAL CASES
    // ==================================================

    @Test
    void constructorShouldInitializeNineCelestialBodies() {
        SolarSystem solarSystem = new SolarSystem();
        assertEquals(9, solarSystem.getPlanets().size());
    }

    @Test
    void constructorShouldInitializeAllExpectedCelestialBodies() {
        SolarSystem solarSystem = new SolarSystem();
        List<String> expectedNames = List.of("Sun", "Mercury", "Venus", "Earth", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune");
        List<String> actualNames = solarSystem.getPlanets().stream().map(Planet::getName).toList();
        assertEquals(expectedNames, actualNames);
    }

    @Test
    void constructorShouldInitializeExactlyOneStar() {
        SolarSystem solarSystem = new SolarSystem();
        long numberOfStars = solarSystem.getPlanets().stream().filter(planet -> planet.getType() == PlanetType.STAR).count();
        assertEquals(1, numberOfStars);
    }

    @Test
    void constructorShouldInitializeSunWithoutOrbit() {
        SolarSystem solarSystem = new SolarSystem();
        Planet sun = solarSystem.getPlanets().get(0);
        assertEquals("Sun", sun.getName());
        assertEquals(PlanetType.STAR, sun.getType());
        assertFalse(sun.hasOrbit());
    }

    @Test
    void constructorShouldInitializeEveryPlanetWithAnOrbit() {
        SolarSystem solarSystem = new SolarSystem();

        for (Planet planet : solarSystem.getPlanets()) {
            if (planet.getType() != PlanetType.STAR) {
                assertTrue(planet.hasOrbit(), planet.getName());
            }
        }
    }

    @Test
    void constructorShouldInitializeCorrectPlanetTypes() {
        SolarSystem solarSystem = new SolarSystem();
        List<PlanetType> expectedTypes = List.of(
                PlanetType.STAR,
                PlanetType.TERRESTRIAL,
                PlanetType.TERRESTRIAL,
                PlanetType.TERRESTRIAL,
                PlanetType.TERRESTRIAL,
                PlanetType.GAS_GIANT,
                PlanetType.GAS_GIANT,
                PlanetType.ICE_GIANT,
                PlanetType.ICE_GIANT
        );

        List<PlanetType> actualTypes = solarSystem.getPlanets().stream().map(Planet::getType).toList();
        assertEquals(expectedTypes, actualTypes);
    }

    @Test
    void getPlanetsShouldReturnNonNullList() {
        SolarSystem solarSystem = new SolarSystem();
        assertNotNull(solarSystem.getPlanets());
    }

    // ==================================================
    // EDGE CASES
    // ==================================================

    @Test
    void getPlanetsShouldReturnSunAtFirstIndex() {
        SolarSystem solarSystem = new SolarSystem();
        assertEquals("Sun", solarSystem.getPlanets().get(0).getName());
    }

    @Test
    void getPlanetsShouldReturnNeptuneAtLastIndex() {
        SolarSystem solarSystem = new SolarSystem();
        List<Planet> planets = solarSystem.getPlanets();
        assertEquals("Neptune", planets.get(planets.size() - 1).getName());
    }

    @Test
    void constructorShouldNotInitializeNullPlanets() {
        SolarSystem solarSystem = new SolarSystem();

        for (Planet planet : solarSystem.getPlanets()) {
            assertNotNull(planet);
        }
    }

    @Test
    void constructorShouldNotInitializeDuplicatePlanetNames() {
        SolarSystem solarSystem = new SolarSystem();
        Set<String> names = new HashSet<>();

        for (Planet planet : solarSystem.getPlanets()) {
            assertTrue(names.add(planet.getName()), "Duplicate planet: " + planet.getName());
        }
    }

    @Test
    void getPlanetsShouldPreservePlanetOrderAcrossCalls() {
        SolarSystem solarSystem = new SolarSystem();
        List<Planet> expected = solarSystem.getPlanets();

        for (int i = 0; i < 100; i++) {
            assertEquals(expected, solarSystem.getPlanets());
        }
    }

    // ==================================================
    // INVALID OPERATIONS
    // ==================================================

    @Test
    void getPlanetsShouldRejectExternalAddition() {
        SolarSystem solarSystem = new SolarSystem();
        List<Planet> planets = solarSystem.getPlanets();
        Planet planet = planets.get(1);

        assertThrows(UnsupportedOperationException.class, () -> planets.add(planet));
    }

    @Test
    void getPlanetsShouldRejectExternalRemoval() {
        SolarSystem solarSystem = new SolarSystem();
        List<Planet> planets = solarSystem.getPlanets();

        assertThrows(UnsupportedOperationException.class, () -> planets.remove(0));
    }

    @Test
    void getPlanetsShouldRejectExternalReplacement() {
        SolarSystem solarSystem = new SolarSystem();
        List<Planet> planets = solarSystem.getPlanets();

        assertThrows(UnsupportedOperationException.class, () -> planets.set(0, planets.get(1)));
    }

    @Test
    void getPlanetsShouldRejectExternalClear() {
        SolarSystem solarSystem = new SolarSystem();
        List<Planet> planets = solarSystem.getPlanets();

        assertThrows(UnsupportedOperationException.class, planets::clear);
    }

    @Test
    void getPlanetsShouldPreserveInternalStateAfterInvalidOperations() {
        SolarSystem solarSystem = new SolarSystem();
        List<Planet> planets = solarSystem.getPlanets();

        assertThrows(UnsupportedOperationException.class, () -> planets.add(planets.get(1)));
        assertThrows(UnsupportedOperationException.class, () -> planets.remove(0));
        assertThrows(UnsupportedOperationException.class, () -> planets.set(0, planets.get(1)));
        assertThrows(UnsupportedOperationException.class, planets::clear);

        assertEquals(9, solarSystem.getPlanets().size());
        assertEquals(planets, solarSystem.getPlanets());
    }

    // ==================================================
    // STATE ROBUSTNESS
    // ==================================================

    @Test
    void getPlanetsShouldRemainConsistentAcrossManyCalls() {
        SolarSystem solarSystem = new SolarSystem();
        List<Planet> expected = solarSystem.getPlanets();

        for (int i = 0; i < 1000; i++) {
            assertEquals(expected, solarSystem.getPlanets());
        }
    }

    @Test
    void solarSystemInstancesShouldContainIndependentPlanets() {
        SolarSystem first = new SolarSystem();
        SolarSystem second = new SolarSystem();

        for (int i = 0; i < first.getPlanets().size(); i++) {
            assertNotSame(first.getPlanets().get(i), second.getPlanets().get(i));
        }
    }

    @Test
    void solarSystemInstancesShouldContainIndependentOrbits() {
        SolarSystem first = new SolarSystem();
        SolarSystem second = new SolarSystem();

        for (int i = 1; i < first.getPlanets().size(); i++) {
            assertNotSame(first.getPlanets().get(i).getOrbit(), second.getPlanets().get(i).getOrbit());
        }
    }

    @Test
    void constructorShouldInitializeConsistentPlanetDataAcrossInstances() {
        SolarSystem first = new SolarSystem();
        SolarSystem second = new SolarSystem();

        for (int i = 0; i < first.getPlanets().size(); i++) {
            Planet firstPlanet = first.getPlanets().get(i);
            Planet secondPlanet = second.getPlanets().get(i);

            assertEquals(firstPlanet.getName(), secondPlanet.getName());
            assertEquals(firstPlanet.getType(), secondPlanet.getType());
            assertEquals(firstPlanet.getPhysicalRadiusKm(), secondPlanet.getPhysicalRadiusKm());
            assertEquals(firstPlanet.getMassKg(), secondPlanet.getMassKg());
            assertEquals(firstPlanet.getRotationPeriodHours(), secondPlanet.getRotationPeriodHours());
        }
    }

    @Test
    void getPlanetsShouldPreservePlanetReferences() {
        SolarSystem solarSystem = new SolarSystem();
        List<Planet> first = solarSystem.getPlanets();
        List<Planet> second = solarSystem.getPlanets();

        for (int i = 0; i < first.size(); i++) {
            assertSame(first.get(i), second.get(i));
        }
    }
}