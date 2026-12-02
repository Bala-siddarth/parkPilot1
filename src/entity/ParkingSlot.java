package entity;

import enums.SlotType;

public class ParkingSlot {

    private String slotId;
    private SlotType slotType;
    private int floorNumber;
    private boolean occupied;
    private Vehicle parkedVehicle;

    public ParkingSlot(String slotId, SlotType slotType, int floorNumber) {
        this.slotId = slotId;
        this.slotType = slotType;
        this.floorNumber = floorNumber;
        this.occupied = false;
        this.parkedVehicle = null;
    }

    public String getSlotId() {
        return slotId;
    }

    public void setSlotId(String slotId) {
        this.slotId = slotId;
    }

    public SlotType getSlotType() {
        return slotType;
    }

    public void setSlotType(SlotType slotType) {
        this.slotType = slotType;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public void setFloorNumber(int floorNumber) {
        this.floorNumber = floorNumber;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }

    public void parkVehicle(Vehicle vehicle) {
        this.parkedVehicle = vehicle;
        this.occupied = true;
    }

    public void removeVehicle() {
        this.parkedVehicle = null;
        this.occupied = false;
    }

    @Override
    public String toString() {
        return "ParkingSlot{" +
                "slotId='" + slotId + '\'' +
                ", slotType=" + slotType +
                ", floorNumber=" + floorNumber +
                ", occupied=" + occupied +
                ", parkedVehicle=" +
                (parkedVehicle != null ? parkedVehicle.getVehicleNumber() : "None") +
                '}';
    }
}
