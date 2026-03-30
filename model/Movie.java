package model;

public class Movie {
    private int movieId;
    private String name;
    private int duration;

    public Movie(int movieId, String name, int duration) {
        this.movieId = movieId;
        this.name = name;
        this.duration = duration;
    }

    public String getName() {
        return name;
    }
}