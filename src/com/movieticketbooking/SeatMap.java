package com.movieticketbooking;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

public class SeatMap implements Serializable {
    private Set<String> bookedSeats = new HashSet<>();
    private int rows = 8;
    private int cols = 8;

    public void displaySeats() {
        System.out.println("\n     1   2   3   4   5   6   7   8");
        System.out.println("   ─────────────────────────────────");
        for (int r = 0; r < rows; r++) {
            char rowLabel = (char) ('A' + r);
            System.out.print(" " + rowLabel + " |");
            for (int c = 1; c <= cols; c++) {
                String seat = rowLabel + "" + c;
                System.out.print(bookedSeats.contains(seat) ? " [X]" : "  O ");
            }
            System.out.println();
        }
        System.out.println("   O = Available   [X] = Booked");
    }

    public boolean bookSeat(String seat) {
        seat = seat.toUpperCase().trim();
        if (!isValidSeat(seat)) return false;
        if (bookedSeats.contains(seat)) return false;
        bookedSeats.add(seat);
        return true;
    }

    public boolean isValidSeat(String seat) {
        if (seat.length() < 2) return false;
        char row = seat.charAt(0);
        if (row < 'A' || row > 'H') return false;
        try {
            int col = Integer.parseInt(seat.substring(1));
            return col >= 1 && col <= 8;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public boolean isSeatBooked(String seat) {
        return bookedSeats.contains(seat.toUpperCase().trim());
    }
}