package entity.kce.in;

import java.util.ArrayList;
import java.util.List;

public class Taxi {

    private int taxiId;
    private char currentPoint;
    private int freeTime;
    private int totalEarnings;

    private List<Booking> bookings;

    public Taxi(int taxiId) {
        this.taxiId = taxiId;
        this.currentPoint = 'A';
        this.freeTime = 0;
        this.totalEarnings = 0;
        bookings = new ArrayList<>();
    }

    public int getTaxiId() { return taxiId; }
    public char getCurrentPoint() { return currentPoint; }
    public void setCurrentPoint(char point) { this.currentPoint = point; }

    public int getFreeTime() { return freeTime; }
    public void setFreeTime(int time) { this.freeTime = time; }

    public int getTotalEarnings() { return totalEarnings; }
    public void addEarnings(int amount) {
        totalEarnings += amount;
    }

    public List<Booking> getBookings() {
        return bookings;
    }
}