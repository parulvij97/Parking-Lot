package strategy;

import models.SpotAssignmentStrategyType;
import models.VehicleType;

public class SpotAssignmentStrategyFactory {

    public static SpotAssignmentStrategy getSpotAssignmentStrategy(SpotAssignmentStrategyType spotAssignmentStrategyType) {
        // we will write the same way if else but here sir skipped
        return new RandomSpotAssignmentStrategy();
    }
}
