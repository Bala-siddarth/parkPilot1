package repository;

import entity.ParkingSlot;

import java.util.Collection;
import java.util.HashMap;

public class SlotRepository {

    private HashMap<String, ParkingSlot> slots;

    public SlotRepository() {
        slots = new HashMap<>();
    }

    public boolean addSlot(ParkingSlot parkingSlot) {

        if (slots.containsKey(parkingSlot.getSlotId())) {
            return false;
        }

        slots.put(parkingSlot.getSlotId(), parkingSlot);
        return true;
    }

    public ParkingSlot getSlot(String slotId) {
        return slots.get(slotId);
    }

    public boolean removeSlot(String slotId) {

        if (!slots.containsKey(slotId)) {
            return false;
        }

        slots.remove(slotId);
        return true;
    }

    public boolean containsSlot(String slotId) {
        return slots.containsKey(slotId);
    }

    public Collection<ParkingSlot> getAllSlots() {
        return slots.values();
    }

    public int getTotalSlots() {
        return slots.size();
    }
}
