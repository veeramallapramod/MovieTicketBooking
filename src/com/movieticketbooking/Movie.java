package com.movieticketbooking;

public class Movie {
    private String name;
    private String genre;
    private int duration; // in minutes

    public Movie(String name, String genre, int duration) {
        this.name = name;
        this.genre = genre;
        this.duration = duration;
    }

    public String getName() { return name; }
    public String getGenre() { return genre; }
    public int getDuration() { return duration; }

    @Override
    public String toString() {
        return String.format("%-25s | Genre: %-12s | Duration: %d mins", name, genre, duration);
    }
}
