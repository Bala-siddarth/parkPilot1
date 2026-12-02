package service;

import entity.ParkingSlot;
import entity.Vehicle;
import repository.SlotRepository;

public class ParkingService {

    private SlotRepository slotRepository;
    private AllocationService allocationService;

    public ParkingService(AllocationService allocationService,
                          SlotRepository slotRepository) {

        this.allocationService = allocationService;
        this.slotRepository = slotRepository;
    }

    public ParkingSlot parkVehicle(Vehicle vehicle) {

        ParkingSlot allocatedSlot = allocationService.allocateSlot(vehicle);

        System.out.println("--------------------------------");
        System.out.println("Vehicle Parked Successfully");
        System.out.println("Vehicle Number : " + vehicle.getVehicleNumber());
        System.out.println("Allocated Slot : " + allocatedSlot.getSlotId());
        System.out.println("--------------------------------");

        return allocatedSlot;
    }

    public void viewAllSlots() {

        System.out.println("\n========== ALL PARKING SLOTS ==========");

        for (ParkingSlot slot : slotRepository.getAllSlots()) {

            String vehicleNumber = "Empty";

            if (slot.isOccupied()) {
                vehicleNumber = slot.getParkedVehicle().getVehicleNumber();
            }

            System.out.println("--------------------------------------");
            System.out.println("Slot ID      : " + slot.getSlotId());
            System.out.println("Floor Number : " + slot.getFloorNumber());
            System.out.println("Slot Type    : " + slot.getSlotType());
            System.out.println("Occupied     : " + slot.isOccupied());
            System.out.println("Vehicle      : " + vehicleNumber);
        }

        System.out.println("--------------------------------------");
    }
    public void removeVehicle(ParkingSlot parkingSlot) {

        if (parkingSlot == null) {
            System.out.println("Invalid Parking Slot.");
            return;
        }

        if (!parkingSlot.isOccupied()) {
            System.out.println("Parking Slot is already empty.");
            return;
        }

        System.out.println("--------------------------------");
        System.out.println("Vehicle Removed Successfully");
        System.out.println("Vehicle Number : " +
                parkingSlot.getParkedVehicle().getVehicleNumber());
        System.out.println("Slot Released : " +
                parkingSlot.getSlotId());

        parkingSlot.removeVehicle();

        System.out.println("--------------------------------");
    }

    public boolean isSlotAvailable(ParkingSlot parkingSlot) {
        return !parkingSlot.isOccupied();
    }
}
