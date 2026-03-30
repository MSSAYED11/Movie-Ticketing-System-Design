package model;
import enums.SeatType;

public class Seat {
    private int seatId;
    private SeatType type;

    public Seat(int seatId, SeatType type) {
        this.seatId = seatId;
        this.type = type;
    }

    public SeatType getType() {
        return type;
    }
}