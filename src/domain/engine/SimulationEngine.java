package domain.engine;

import domain.Position;

public interface SimulationEngine {
    void update(double deltaDays);
    void reset();
    Position getPlanetPosition(int index);
}
