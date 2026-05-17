package services;

import exceptions.GateNotFoundException;
import models.*;
import repositories.GateRepository;
import repositories.ParkingLotRepository;
import repositories.TicketRepository;
import repositories.VehicleRepository;
import strategy.SpotAssignmentStrategy;
import strategy.SpotAssignmentStrategyFactory;

import java.util.Date;
import java.util.Optional;

public class TicketService {
    private GateRepository gateRepository;
    private VehicleRepository vehicleRepository;
    private ParkingLotRepository parkingLotRepository;
    private TicketRepository ticketRepository;

    public TicketService(GateRepository gateRepository,VehicleRepository vehicleRepository,ParkingLotRepository parkingLotRepository, TicketRepository ticketRepository) {
        this.gateRepository = gateRepository;
        this.vehicleRepository = vehicleRepository;
        this.parkingLotRepository = parkingLotRepository;
        this.ticketRepository = ticketRepository;
    }

    public Ticket issueTicket(VehicleType vehicleType, String vehicleNumber, String vehicleOwnerName, Long gateId) throws GateNotFoundException {
           Ticket ticket=new Ticket();
           ticket.setEntryTime(new Date());
           Optional<Gate> optionalGate=gateRepository.findById(gateId);
           if(optionalGate.isEmpty()) {
               throw new GateNotFoundException();
           }
           Gate gate=optionalGate.get();
           ticket.setGeneratedAt(gate);
           ticket.setGeneratedBy(gate.getOperator());

           Vehicle savedVehicle;

           Optional<Vehicle> optionalVehicle=vehicleRepository.findVehicleByNumber(vehicleNumber);
           if(optionalVehicle.isEmpty()) {
               Vehicle vehicle=new Vehicle();
               vehicle.setVehicleType(vehicleType);
               vehicle.setOwnerName(vehicleOwnerName);
               vehicle.setNumber(vehicleNumber);
               savedVehicle=vehicleRepository.save(vehicle);
           }
           else {
               savedVehicle = optionalVehicle.get();
           }
           ticket.setVehicle(savedVehicle);
        ParkingLot parkingLot=parkingLotRepository.findByGate(gate);
        SpotAssignmentStrategyType type=parkingLot.getSpotAssignmentStrategyType();
        SpotAssignmentStrategy tpe=SpotAssignmentStrategyFactory.getSpotAssignmentStrategy(type);
        ticket.setAssignedSpot(tpe.getSpot(parkingLot,vehicleType));
        return ticketRepository.save(ticket);
    }
}
//and lets say if we get a null from the spotassignment strategy method getspot then we can throw an exception no parking spot available something like that
// we will assign number also like ticket.setNumber() anything here we have forgot to do so
