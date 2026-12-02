package entity;

import enums.TicketStatus;

import java.time.LocalDateTime;

public class Ticket {

    private String ticketId;
    private Vehicle vehicle;
    private ParkingSlot parkingSlot;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private TicketStatus ticketStatus;

    public Ticket(String ticketId, Vehicle vehicle, ParkingSlot parkingSlot) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.parkingSlot = parkingSlot;
        this.entryTime = LocalDateTime.now();
        this.exitTime = null;
        this.ticketStatus = TicketStatus.ACTIVE;
    }

    public String getTicketId() {
        return ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSlot getParkingSlot() {
        return parkingSlot;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public TicketStatus getTicketStatus() {
        return ticketStatus;
    }

    public void closeTicket() {
        this.exitTime = LocalDateTime.now();
        this.ticketStatus = TicketStatus.COMPLETED;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "ticketId='" + ticketId + '\'' +
                ", vehicle=" + vehicle.getVehicleNumber() +
                ", slot=" + parkingSlot.getSlotId() +
                ", entryTime=" + entryTime +
                ", exitTime=" + exitTime +
                ", status=" + ticketStatus +
                '}';
    }
}
