package repositories;

import models.Gate;
import models.ParkingLot;

import java.util.HashMap;
import java.util.Map;

public class ParkingLotRepository {

    private Map<Long,ParkingLot> lots=new HashMap<>();

    public ParkingLot findByGate(Gate gate) {
        for(ParkingLot plot:lots.values()){
            if(plot.getGates().contains(gate)){
                return plot;
            }
        }
        return null;
    }
}
