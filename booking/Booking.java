package booking;

import model.Show;
import model.ShowSeat;

import java.util.List;

public class Booking {
    private int bookingId;
    private Show show;
    private List<ShowSeat> bookedSeats;

    public Booking(int bookingId, Show show, List<ShowSeat> bookedSeats) {
        this.bookingId = bookingId;
        this.show = show;
        this.bookedSeats = bookedSeats;
    }
}