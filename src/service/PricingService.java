package service;

import entity.Ticket;
import enums.VehicleType;

import java.time.Duration;

public class PricingService {

    public double calculateParkingFee(Ticket ticket) {

        if (ticket.getExitTime() == null) {
            return 0;
        }

        long hours = Duration.between(
                ticket.getEntryTime(),
                ticket.getExitTime()
        ).toHours();

        if (hours == 0) {
            hours = 1;
        }

        double ratePerHour = getRatePerHour(
                ticket.getVehicle().getVehicleType()
        );

        return hours * ratePerHour;
    }

    private double getRatePerHour(VehicleType vehicleType) {

        switch (vehicleType) {

            case BIKE:
                return 20;

            case CAR:
                return 50;

            case SUV:
                return 70;

            case BUS:
                return 100;

            case TRUCK:
                return 120;

            default:
                return 0;
        }
    }
}
