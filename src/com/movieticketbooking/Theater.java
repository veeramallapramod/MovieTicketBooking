package com.movieticketbooking;

import java.util.ArrayList;
import java.util.List;

public class Theater {
    private String name;
    private String location;
    private List<Showtime> showtimes;

    public Theater(String name, String location) {
        this.name = name;
        this.location = location;
        this.showtimes = new ArrayList<>();
    }

    public String getName() { return name; }
    public String getLocation() { return location; }
    public List<Showtime> getShowtimes() { return showtimes; }

    public void addShowtime(Showtime showtime) {
        showtimes.add(showtime);
    }

    public List<Showtime> getShowtimesForMovie(String movieName) {
        List<Showtime> result = new ArrayList<>();
        for (Showtime s : showtimes) {
            if (s.getMovie().getName().equalsIgnoreCase(movieName)) {
                result.add(s);
            }
        }
        return result;
    }

    @Override
    public String toString() {
        return String.format("Theater: %-20s | Location: %s", name, location);
    }
}
