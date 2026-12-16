package model;

import java.io.Serializable;


public class Flight implements Serializable {
    private static final long serialVersionUID = 3L;

    // Private fields - ENCAPSULATION
    private String airlineName;
    private String flightNo;
    private String source;
    private String destination;
    private String departureTime;
    private int availableSeats;
    private String flightType; // Economy, Business, First Class
    private double price;

    // Constructor
    public Flight(String airlineName, String flightNo, String source,
                  String destination, String departureTime,
                  int availableSeats, String flightType, double price) {
        this.airlineName    = airlineName;
        this.flightNo       = flightNo;
        this.source         = source;
        this.destination    = destination;
        this.departureTime  = departureTime;
        this.availableSeats = availableSeats;
        this.flightType     = flightType;
        this.price          = price;
    }

    // Getters
    public String getAirlineName()    { return airlineName; }
    public String getFlightNo()       { return flightNo; }
    public String getSource()         { return source; }
    public String getDestination()    { return destination; }
    public String getDepartureTime()  { return departureTime; }
    public int    getAvailableSeats() { return availableSeats; }
    public String getFlightType()     { return flightType; }
    public double getPrice()          { return price; }

    // Setters
    public void setAirlineName(String airlineName)       { this.airlineName = airlineName; }
    public void setFlightNo(String flightNo)             { this.flightNo = flightNo; }
    public void setSource(String source)                 { this.source = source; }
    public void setDestination(String destination)       { this.destination = destination; }
    public void setDepartureTime(String departureTime)   { this.departureTime = departureTime; }
    public void setAvailableSeats(int availableSeats)    { this.availableSeats = availableSeats; }
    public void setFlightType(String flightType)         { this.flightType = flightType; }
    public void setPrice(double price)                   { this.price = price; }

    // Decrease seat count after booking
    public boolean bookSeat() {
        if (availableSeats > 0) {
            availableSeats--;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return flightNo + " | " + airlineName + " | " + source + " → " + destination
                + " | Dep: " + departureTime + " | Type: " + flightType
                + " | Price: PKR " + price + " | Seats: " + availableSeats;
    }
}
