package model;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;
public class Ticket implements Serializable {
    private static final long serialVersionUID = 5L;

    private String ticketId;
    private Passenger passenger;
    private Flight flight;
    private Seat seat;
    private double price;
    private String bookingTime;

    // Constructor
    public Ticket(Passenger passenger, Flight flight, Seat seat, double price) {
        this.ticketId    = "TKT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.passenger   = passenger;
        this.flight      = flight;
        this.seat        = seat;
        this.price       = price;
        this.bookingTime = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
    }

    // Getters
    public String    getTicketId()    { return ticketId; }
    public Passenger getPassenger()   { return passenger; }
    public Flight    getFlight()      { return flight; }
    public Seat      getSeat()        { return seat; }
    public double    getPrice()       { return price; }
    public String    getBookingTime() { return bookingTime; }

    /** Generates a formatted ticket string for display */
    public String generateTicket() {
        return "╔══════════════════════════════════════════════╗\n"
             + "║         AIRLINE BOOKING SYSTEM               ║\n"
             + "║              BOARDING PASS                   ║\n"
             + "╠══════════════════════════════════════════════╣\n"
             + "║  Ticket ID   : " + padRight(ticketId, 30) + "║\n"
             + "║  Booking Time: " + padRight(bookingTime, 30) + "║\n"
             + "╠══════════════════════════════════════════════╣\n"
             + "║  PASSENGER DETAILS                           ║\n"
             + "║  Name        : " + padRight(passenger.getName(), 30) + "║\n"
             + "║  Passport/ID : " + padRight(passenger.getId(), 30) + "║\n"
             + "║  Age         : " + padRight(String.valueOf(passenger.getAge()), 30) + "║\n"
             + "╠══════════════════════════════════════════════╣\n"
             + "║  FLIGHT DETAILS                              ║\n"
             + "║  Airline     : " + padRight(flight.getAirlineName(), 30) + "║\n"
             + "║  Flight No   : " + padRight(flight.getFlightNo(), 30) + "║\n"
             + "║  From        : " + padRight(flight.getSource(), 30) + "║\n"
             + "║  To          : " + padRight(flight.getDestination(), 30) + "║\n"
             + "║  Departure   : " + padRight(flight.getDepartureTime(), 30) + "║\n"
             + "║  Class       : " + padRight(flight.getFlightType(), 30) + "║\n"
             + "╠══════════════════════════════════════════════╣\n"
             + "║  SEAT DETAILS                                ║\n"
             + "║  Seat Type   : " + padRight(seat.getSeatType(), 30) + "║\n"
             + "╠══════════════════════════════════════════════╣\n"
             + "║  PAYMENT                                     ║\n"
             + "║  Total Price : PKR " + padRight(String.format("%.2f", price), 27) + "║\n"
             + "╚══════════════════════════════════════════════╝\n"
             + "      Thank you for flying with us!\n";
    }

    /** Returns a short summary for session history */
    public String getDetails() {
        return "[" + bookingTime + "] " + ticketId + " | " 
               + passenger.getName() + " | "
               + flight.getSource() + " → " + flight.getDestination()
               + " | PKR " + String.format("%.2f", price);
    }

    private String padRight(String s, int n) {
        if (s == null) s = "";
        if (s.length() > n) s = s.substring(0, n);
        return String.format("%-" + n + "s", s);
    }

    @Override
    public String toString() {
        return getDetails();
    }
}
