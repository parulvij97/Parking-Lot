package repositories;

import models.Ticket;

import java.util.HashMap;

public class TicketRepository {
    private HashMap<Long,Ticket> tickets=new HashMap<>();
    private long id=1;

    public Ticket save(Ticket ticket) {
        ticket.setId(id);
        id++;
        tickets.put(id, ticket);
        return ticket;
    }
}
