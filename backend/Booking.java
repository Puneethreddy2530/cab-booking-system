package backend;

import java.util.Date;

public class Booking {
    private static long counter = 1000;
    private final String bookingId, username, cabId, source, destination;
    private final Date bookingTime;
    private final double fare;
    private final int etaMinutes;
    private final Cab cab;

    public Booking(String username, String cabId, String source, String destination,
                   Date bookingTime, double fare, int etaMinutes, Cab cab) {
        this.bookingId = "BKG" + (++counter);
        this.username = username;
        this.cabId = cabId;
        this.source = source;
        this.destination = destination;
        this.bookingTime = bookingTime;
        this.fare = fare;
        this.etaMinutes = etaMinutes;
        this.cab = cab;
    }

    public String getBookingId() { return bookingId; }
    public String getUsername() { return username; }
    public String getCabId() { return cabId; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public Date getBookingTime() { return bookingTime; }
    public double getFare() { return fare; }
    public int getEtaMinutes() { return etaMinutes; }
    public Cab getCab() { return cab; }
}
