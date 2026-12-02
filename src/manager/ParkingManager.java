package manager;

import entity.ParkingSlot;
import entity.Payment;
import entity.Ticket;
import entity.Vehicle;
import enums.SlotType;
import repository.PaymentRepository;
import repository.SlotRepository;
import repository.TicketRepository;
import repository.VehicleRepository;
import service.AllocationService;
import service.ParkingService;
import service.PaymentService;
import service.PricingService;
import service.TicketService;

import java.util.ArrayList;
import java.util.Comparator;

public class ParkingManager {

    private ParkingService parkingService;
    private TicketService ticketService;
    private PaymentService paymentService;

    private SlotRepository slotRepository;
    private VehicleRepository vehicleRepository;

    public ParkingManager(SlotRepository slotRepository,
                          TicketRepository ticketRepository,
                          PaymentRepository paymentRepository) {

        this.slotRepository = slotRepository;
        this.vehicleRepository = new VehicleRepository();

        initializeParkingSlots();

        AllocationService allocationService = new AllocationService(this.slotRepository);
        PricingService pricingService = new PricingService();

        this.parkingService = new ParkingService(allocationService,this.slotRepository);
        this.ticketService = new TicketService(ticketRepository);
        this.paymentService = new PaymentService(paymentRepository, pricingService);

        System.out.println("Parking Slots Initialized : "
                + this.slotRepository.getTotalSlots());
    }
    public void viewAllSlots() {

        ArrayList<ParkingSlot> slotList =
                new ArrayList<>(slotRepository.getAllSlots());

        slotList.sort((slot1, slot2) ->
                slot1.getSlotId().compareTo(slot2.getSlotId()));

        System.out.println("\n=================================================================================");
        System.out.printf("%-10s %-8s %-10s %-12s %-15s%n",
                "Slot ID", "Floor", "Type", "Status", "Vehicle");
        System.out.println("=================================================================================");

        for (ParkingSlot slot : slotList) {

            String status = slot.isOccupied() ? "Occupied" : "Available";
            String vehicle = slot.isOccupied()
                    ? slot.getParkedVehicle().getVehicleNumber()
                    : "-";

            System.out.printf("%-10s %-8d %-10s %-12s %-15s%n",
                    slot.getSlotId(),
                    slot.getFloorNumber(),
                    slot.getSlotType(),
                    status,
                    vehicle);
        }

        System.out.println("=================================================================================");
    }
    private void initializeParkingSlots() {

        // Floor 1
        slotRepository.addSlot(new ParkingSlot("SLOT101", SlotType.BIKE, 1));
        slotRepository.addSlot(new ParkingSlot("SLOT102", SlotType.BIKE, 1));
        slotRepository.addSlot(new ParkingSlot("SLOT103", SlotType.CAR, 1));
        slotRepository.addSlot(new ParkingSlot("SLOT104", SlotType.CAR, 1));
        slotRepository.addSlot(new ParkingSlot("SLOT105", SlotType.LARGE, 1));

        // Floor 2
        slotRepository.addSlot(new ParkingSlot("SLOT201", SlotType.BIKE, 2));
        slotRepository.addSlot(new ParkingSlot("SLOT202", SlotType.BIKE, 2));
        slotRepository.addSlot(new ParkingSlot("SLOT203", SlotType.CAR, 2));
        slotRepository.addSlot(new ParkingSlot("SLOT204", SlotType.CAR, 2));
        slotRepository.addSlot(new ParkingSlot("SLOT205", SlotType.LARGE, 2));

        // Floor 3
        slotRepository.addSlot(new ParkingSlot("SLOT301", SlotType.BIKE, 3));
        slotRepository.addSlot(new ParkingSlot("SLOT302", SlotType.CAR, 3));
        slotRepository.addSlot(new ParkingSlot("SLOT303", SlotType.LARGE, 3));
    }

    public Ticket parkVehicle(Vehicle vehicle) {

        if (vehicleRepository.containsVehicle(vehicle.getVehicleNumber())) {
            System.out.println("Vehicle is already parked.");
            return null;
        }

        ParkingSlot parkingSlot = parkingService.parkVehicle(vehicle);

        vehicleRepository.addVehicle(vehicle);

        Ticket ticket = ticketService.createTicket(vehicle, parkingSlot);

        System.out.println("Ticket Generated : " + ticket.getTicketId());

        return ticket;
    }

    public void exitVehicle(String ticketId) {

        Ticket ticket = ticketService.getTicket(ticketId);

        if (ticket == null) {
            System.out.println("Invalid Ticket ID");
            return;
        }

        ticketService.closeTicket(ticketId);

        parkingService.removeVehicle(ticket.getParkingSlot());

        Payment payment = paymentService.makePayment(ticket);

        vehicleRepository.removeVehicle(
                ticket.getVehicle().getVehicleNumber()
        );

        System.out.println("Payment Completed : " + payment.getPaymentId());
    }

    public void viewTickets() {
        ticketService.displayAllTickets();
    }

    public void viewPayments() {
        paymentService.displayAllPayments();
    }
}