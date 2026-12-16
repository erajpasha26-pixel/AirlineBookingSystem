package model;

import java.io.Serializable;


public class Seat implements Serializable {
    private static final long serialVersionUID = 4L;

    private String seatType; // Window, Middle, Aisle

    public Seat(String seatType) {
        this.seatType = seatType;
    }

    public String getSeatType() { return seatType; }
    public void setSeatType(String seatType) { this.seatType = seatType; }

    @Override
    public String toString() {
        return "Seat{Type='" + seatType + "'}";
    }
}
