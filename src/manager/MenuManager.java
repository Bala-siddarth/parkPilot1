package manager;

import entity.Vehicle;
import enums.VehicleType;
import repository.PaymentRepository;
import repository.SlotRepository;
import repository.TicketRepository;
import repository.VehicleRepository;

import java.util.Scanner;

public class MenuManager {

    private Scanner scanner;
    private ParkingManager parkingManager;

    public MenuManager() {

        scanner = new Scanner(System.in);

        SlotRepository slotRepository = new SlotRepository();
        TicketRepository ticketRepository = new TicketRepository();
        PaymentRepository paymentRepository = new PaymentRepository();

        parkingManager = new ParkingManager(
                slotRepository,
                ticketRepository,
                paymentRepository
        );
    }

    public void start() {

        int choice;

        do {

            System.out.println("\n========== PARK PILOT ==========");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Exit Vehicle");
            System.out.println("3. View Tickets");
            System.out.println("4. View Payments");
            System.out.println("5. View All Slots");
            System.out.println("6. Exit");
            System.out.print("Enter Choice : ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    parkVehicle();
                    break;

                case 2:
                    exitVehicle();
                    break;

                case 3:
                    parkingManager.viewTickets();
                    break;

                case 4:
                    parkingManager.viewPayments();
                    break;
                case 5:
                    parkingManager.viewAllSlots();
                    break;
                case 6:
                    System.out.println("Thank You...");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 6);
    }

    private void parkVehicle() {

        System.out.print("Vehicle Number : ");
        String vehicleNumber = scanner.nextLine();

        System.out.print("Owner Name : ");
        String ownerName = scanner.nextLine();

        System.out.print("Owner Phone : ");
        String ownerPhone = scanner.nextLine();

        System.out.println("1. BIKE");
        System.out.println("2. CAR");
        System.out.println("3. SUV");
        System.out.println("4. BUS");
        System.out.println("5. TRUCK");

        System.out.print("Select Vehicle Type : ");

        int option = scanner.nextInt();
        scanner.nextLine();

        VehicleType vehicleType;

        switch (option) {

            case 1:
                vehicleType = VehicleType.BIKE;
                break;

            case 2:
                vehicleType = VehicleType.CAR;
                break;

            case 3:
                vehicleType = VehicleType.SUV;
                break;

            case 4:
                vehicleType = VehicleType.BUS;
                break;

            case 5:
                vehicleType = VehicleType.TRUCK;
                break;

            default:
                System.out.println("Invalid Vehicle Type.");
                return;
        }

        Vehicle vehicle = new Vehicle(
                vehicleNumber,
                vehicleType,
                ownerName,
                ownerPhone
        );

        try {

            parkingManager.parkVehicle(vehicle);

        } catch (Exception e) {

            System.out.println();
            System.out.println("==============================");
            System.out.println(e.getMessage());
            System.out.println("==============================");

        }
    }

    private void exitVehicle() {

        System.out.print("Enter Ticket ID : ");
        String ticketId = scanner.nextLine();

        parkingManager.exitVehicle(ticketId);
    }
}
