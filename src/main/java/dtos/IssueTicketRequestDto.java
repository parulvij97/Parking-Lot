package dtos;

import lombok.Getter;
import lombok.Setter;
import models.Gate;
import models.VehicleType;
@Getter
@Setter
public class IssueTicketRequestDto {//what details i need from client side so that i can issue a ticket
    private VehicleType vehicleType;
    private String vehicleNumber;
    private String vehicleOwnerName;
    private Long gateId;
}
//we can put here vehicle ve also but in dto we generally dont expose our models we instead write like this separately what we want
//I choosed vehicle details because in the ticket class this attribute was there and it needs to come from outside and then i opened this class what all was there written separately here in the requestDto