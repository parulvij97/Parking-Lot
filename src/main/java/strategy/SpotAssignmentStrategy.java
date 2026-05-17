package strategy;

import models.ParkingLot;
import models.ParkingSpot;
import models.VehicleType;

public interface SpotAssignmentStrategy {

    public ParkingSpot getSpot(ParkingLot parkingLot, VehicleType vehicleType);
}
// Based on the vehicle type we are assigning the strategy that's why we are taking vehicle type as the input
// I am passing parking spot as the input to this method because from this I can have access to parking floor, from there I can get parking spots I can get the status which one is empty,filled
// We can have different strategies closest to entry, closest to exit etc like this but the interviewer is not interested in how u are building strategy, he sees just random code okay this is how u are assigning