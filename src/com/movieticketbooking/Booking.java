package com.movieticketbooking;

public class Booking {
    private static int bookingCounter = 1000;

    private int bookingId;
    private String customerName;
    private Showtime showtime;
    private Theater theater;
    private int numTickets;
private Payment payment;

    public Booking(String customerName, Showtime showtime, Theater theater, int numTickets) {
        this.bookingId = ++bookingCounter;
        this.customerName = customerName;
        this.showtime = showtime;
        this.theater = theater;
        this.numTickets = numTickets;
    }

    public int getBookingId() { return bookingId; }
    public String getCustomerName() { return customerName; }
    public Showtime getShowtime() { return showtime; }
    public Theater getTheater() { return theater; }
    public int getNumTickets() { return numTickets; }

    @Override
    public String toString() {
        return String.format(
            "\n  Booking ID   : #%d" +
            "\n  Customer     : %s" +
            "\n  Movie        : %s" +
            "\n  Theater      : %s (%s)" +
            "\n  Showtime     : %s" +
            "\n  Tickets      : %d",
            bookingId, customerName,
            showtime.getMovie().getName(),
            theater.getName(), theater.getLocation(),
            showtime.getTime(),
            numTickets
        );
    }
        public Payment getPayment() { return payment; }
        public void setPayment(Payment payment) { this.payment = payment; }
}
