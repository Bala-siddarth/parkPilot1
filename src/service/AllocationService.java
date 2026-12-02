package service;

import entity.ParkingSlot;
import entity.Vehicle;
import enums.SlotType;
import enums.VehicleType;
import exception.ParkingFullException;
import repository.SlotRepository;

public class AllocationService {

    private SlotRepository slotRepository;

    public AllocationService(SlotRepository slotRepository) {
        this.slotRepository = slotRepository;
    }

    public ParkingSlot allocateSlot(Vehicle vehicle) {

        SlotType requiredSlot = getRequiredSlot(vehicle.getVehicleType());

        for (ParkingSlot slot : slotRepository.getAllSlots()) {

            if (!slot.isOccupied() &&
                    slot.getSlotType() == requiredSlot) {

                slot.parkVehicle(vehicle);
                return slot;
            }
        }

        throw new ParkingFullException("No parking slot available for "
                + vehicle.getVehicleType());
    }

    private SlotType getRequiredSlot(VehicleType vehicleType) {

        switch (vehicleType) {

            case BIKE:
                return SlotType.BIKE;

            case CAR:
            case SUV:
                return SlotType.CAR;

            case BUS:
            case TRUCK:
                return SlotType.LARGE;

            default:
                throw new IllegalArgumentException("Invalid Vehicle Type");
        }
    }
}
