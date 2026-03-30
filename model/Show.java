package model;

import java.util.List;

public class Show {
    private int showId;
    private Movie movie;
    private Screen screen;
    private List<ShowSeat> seats;

    public Show(int showId, Movie movie, Screen screen, List<ShowSeat> seats) {
        this.showId = showId;
        this.movie = movie;
        this.screen = screen;
        this.seats = seats;
    }

    public List<ShowSeat> getSeats() {
        return seats;
    }

    public Movie getMovie() {
        return movie;
    }
}