package entity;

import java.util.ArrayList;

public class ParkingFloor {

    private int floorNumber;
    private ArrayList<ParkingSlot> parkingSlots;

    public ParkingFloor(int floorNumber) {
        this.floorNumber = floorNumber;
        this.parkingSlots = new ArrayList<>();
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public void setFloorNumber(int floorNumber) {
        this.floorNumber = floorNumber;
    }

    public ArrayList<ParkingSlot> getParkingSlots() {
        return parkingSlots;
    }

    public void addParkingSlot(ParkingSlot parkingSlot) {
        parkingSlots.add(parkingSlot);
    }

    public int getTotalSlots() {
        return parkingSlots.size();
    }

    public int getAvailableSlots() {
        int count = 0;

        for (ParkingSlot slot : parkingSlots) {
            if (!slot.isOccupied()) {
                count++;
            }
        }

        return count;
    }

    @Override
    public String toString() {
        return "ParkingFloor{" +
                "floorNumber=" + floorNumber +
                ", totalSlots=" + getTotalSlots() +
                ", availableSlots=" + getAvailableSlots() +
                '}';
    }
}
