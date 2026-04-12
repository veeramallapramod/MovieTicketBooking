package com.movieticketbooking;

public class Showtime {
    private Movie movie;
    private String time;
    private int availableSeats;
    private SeatMap seatMap = new SeatMap();

    public Showtime(Movie movie, String time, int availableSeats) {
        this.movie = movie;
        this.time = time;
        this.availableSeats = availableSeats;
    }

    public Movie getMovie() { return movie; }
    public String getTime() { return time; }
    public int getAvailableSeats() { return availableSeats; }

    public boolean bookSeat() {
        if (availableSeats > 0) {
            availableSeats--;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("Movie: %-25s | Time: %-8s | Seats Available: %d",
                movie.getName(), time, availableSeats);
    }
    public SeatMap getSeatMap() { return seatMap; }
}
