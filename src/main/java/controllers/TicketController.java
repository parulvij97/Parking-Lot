package controllers;

import dtos.IssueTicketRequestDto;
import dtos.IssueTicketResponseDto;
import models.ResponseStatus;
import models.Ticket;
import services.TicketService;

public class TicketController {
    private TicketService ticketService;
    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    public IssueTicketResponseDto issueTicket(IssueTicketRequestDto issueTicketRequestDto) {
        IssueTicketResponseDto issueTicketResponseDto = new IssueTicketResponseDto();
        Ticket ticket;
        try {
            ticket = ticketService.issueTicket(issueTicketRequestDto.getVehicleType(), issueTicketRequestDto.getVehicleNumber(), issueTicketRequestDto.getVehicleOwnerName(), issueTicketRequestDto.getGateId());
        }catch(Exception e){
            issueTicketResponseDto.setStatus(ResponseStatus.FAILURE);
            issueTicketResponseDto.setFailureReason(e.getMessage());
            return issueTicketResponseDto;
        }
        issueTicketResponseDto.setStatus(ResponseStatus.SUCCESS);
        issueTicketResponseDto.setTicket(ticket);
        return issueTicketResponseDto;
    }
}
