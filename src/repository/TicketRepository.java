package repository;

import entity.Ticket;

import java.util.Collection;
import java.util.HashMap;

public class TicketRepository {

    private HashMap<String, Ticket> tickets;

    public TicketRepository() {
        tickets = new HashMap<>();
    }

    public boolean addTicket(Ticket ticket) {

        if (tickets.containsKey(ticket.getTicketId())) {
            return false;
        }

        tickets.put(ticket.getTicketId(), ticket);
        return true;
    }

    public Ticket getTicket(String ticketId) {
        return tickets.get(ticketId);
    }

    public boolean removeTicket(String ticketId) {

        if (!tickets.containsKey(ticketId)) {
            return false;
        }

        tickets.remove(ticketId);
        return true;
    }

    public boolean containsTicket(String ticketId) {
        return tickets.containsKey(ticketId);
    }

    public Collection<Ticket> getAllTickets() {
        return tickets.values();
    }

    public int getTotalTickets() {
        return tickets.size();
    }
}
