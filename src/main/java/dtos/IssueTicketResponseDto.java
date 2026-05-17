package dtos;

import lombok.Getter;
import lombok.Setter;
import models.ResponseStatus;
import models.Ticket;

@Getter
@Setter
public class IssueTicketResponseDto {
    private Ticket ticket;//we are using directly as we dont wnt to expose internal attributes
    private ResponseStatus status;//we are doing this as if there is some error so someone can read it
    private String failureReason;

}
//In this request we need to send all the details that my ticket class has so one option is copy paste all the attributes of the ticket class
//and another option is just to put- private Ticket ticket; like this just to save the time
//but if I am using a springboot app I can use and pass the java object to the frontend directly
//What Spring Boot does automatically:
// 1) Takes the Java object Ticket
//2) Converts it into JSON
//3) Sends that JSON to frontend
//So Java object is NOT sent as Java, it is converted to JSON.
//This conversion is done by Jackson automatically.