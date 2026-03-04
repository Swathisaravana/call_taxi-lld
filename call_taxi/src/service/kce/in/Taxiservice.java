package service.kce.in;

import java.util.List;

import entity.kce.in.Booking;
import entity.kce.in.Taxi;

public class Taxiservice {

    private List<Taxi> taxis;
    private static int bookingId = 1;

    public Taxiservice(List<Taxi> taxis) {
        this.taxis = taxis;
    }

    // Distance calculation
    private int distance(char from, char to) {
        return Math.abs(from - to) * 15;
    }

    // Fare calculation
    private int calculateFare(int distance) {

        if(distance <= 5)
            return 100;

        return 100 + (distance - 5) * 10;
    }

    // Taxi Allocation
    private Taxi allocateTaxi(char pickup,
                              int pickupTime) {

        Taxi allocatedTaxi = null;
        int minDistance = Integer.MAX_VALUE;

        for(Taxi taxi : taxis) {

            if(taxi.getFreeTime() <= pickupTime) {

                int dist =
                  Math.abs(
                  taxi.getCurrentPoint() - pickup);

                if(allocatedTaxi == null ||
                   dist < minDistance ||
                  (dist == minDistance &&
                   taxi.getTotalEarnings()
                   < allocatedTaxi.getTotalEarnings())) {

                    allocatedTaxi = taxi;
                    minDistance = dist;
                }
            }
        }
        return allocatedTaxi;
    }

    // Booking Method
    public void bookTaxi(int customerId,
                         char from,
                         char to,
                         int pickupTime) {

        Taxi taxi =
            allocateTaxi(from, pickupTime);

        if(taxi == null) {
            System.out.println(
            "Booking Rejected");
            return;
        }

        int dist = distance(from, to);
        int amount = calculateFare(dist);

        int travelTime =
            Math.abs(from - to);

        int dropTime =
            pickupTime + travelTime;

        Booking booking =
            new Booking(
                bookingId++,
                customerId,
                from,
                to,
                pickupTime,
                dropTime,
                amount
            );

        taxi.getBookings().add(booking);
        taxi.addEarnings(amount);
        taxi.setCurrentPoint(to);
        taxi.setFreeTime(dropTime);

        System.out.println(
        "Taxi-" +
        taxi.getTaxiId()
        + " is allotted");
    }

    // Display Details
    public void displayTaxiDetails() {

        for(Taxi taxi : taxis) {

            if(taxi.getBookings().isEmpty())
                continue;

            System.out.println(
            "\nTaxi-" + taxi.getTaxiId()
            + " Total Earnings: Rs."
            + taxi.getTotalEarnings());

            for(Booking b :
                taxi.getBookings()) {

                System.out.println(
                b.getBookingId()+" "
                +b.getCustomerId()+" "
                +b.getFrom()+" "
                +b.getTo()+" "
                +b.getPickupTime()+" "
                +b.getDropTime()+" "
                +b.getAmount());
            }
        }
    }
}