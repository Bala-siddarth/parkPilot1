package service;

import entity.ParkingSlot;
import entity.Ticket;
import entity.Vehicle;
import manager.IDGenerator;
import repository.TicketRepository;

public class TicketService {

    private TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public Ticket createTicket(Vehicle vehicle, ParkingSlot parkingSlot) {

        String ticketId = IDGenerator.generateTicketId();

        Ticket ticket = new Ticket(ticketId, vehicle, parkingSlot);

        ticketRepository.addTicket(ticket);

        return ticket;
    }

    public Ticket getTicket(String ticketId) {
        return ticketRepository.getTicket(ticketId);
    }

    public void closeTicket(String ticketId) {

        Ticket ticket = ticketRepository.getTicket(ticketId);

        if (ticket == null) {
            System.out.println("Ticket Not Found.");
            return;
        }

        ticket.closeTicket();

        System.out.println("----------------------------");
        System.out.println("Ticket Closed Successfully");
        System.out.println("Ticket ID : " + ticket.getTicketId());
        System.out.println("----------------------------");
    }

    public void displayAllTickets() {

        if (ticketRepository.getTotalTickets() == 0) {
            System.out.println("No Tickets Found.");
            return;
        }

        for (Ticket ticket : ticketRepository.getAllTickets()) {
            System.out.println(ticket);
        }
    }
}
