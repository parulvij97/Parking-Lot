package strategy;

import models.*;

public class RandomSpotAssignmentStrategy implements SpotAssignmentStrategy {
    @Override
    public ParkingSpot getSpot(ParkingLot parkingLot, VehicleType vehicleType) {
        for (ParkingFloor floor : parkingLot.getParkingFloors()) {
            for (ParkingSpot spot : floor.getParkingSpots()) {
                if (spot.getSupportedVehicleTypes().contains(vehicleType) && spot.getParkingSpotStatus().equals(ParkingSpotStatus.EMPTY)) {
                    return spot;
                }
            }

        }
        return null;
    }
}
