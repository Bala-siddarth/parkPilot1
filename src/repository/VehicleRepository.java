package repository;

import entity.Vehicle;

import java.util.Collection;
import java.util.HashMap;

public class VehicleRepository {

    private HashMap<String, Vehicle> vehicles;

    public VehicleRepository() {
        vehicles = new HashMap<>();
    }

    public boolean addVehicle(Vehicle vehicle) {

        if (vehicles.containsKey(vehicle.getVehicleNumber())) {
            return false;
        }

        vehicles.put(vehicle.getVehicleNumber(), vehicle);
        return true;
    }

    public Vehicle getVehicle(String vehicleNumber) {
        return vehicles.get(vehicleNumber);
    }

    public boolean removeVehicle(String vehicleNumber) {

        if (!vehicles.containsKey(vehicleNumber)) {
            return false;
        }

        vehicles.remove(vehicleNumber);
        return true;
    }

    public boolean containsVehicle(String vehicleNumber) {
        return vehicles.containsKey(vehicleNumber);
    }

    public Collection<Vehicle> getAllVehicles() {
        return vehicles.values();
    }

    public int getTotalVehicles() {
        return vehicles.size();
    }
}
