package com.movieticketbooking;

import java.util.*;

public class MovieTicketBookingSystem {

    private List<Movie> movies = new ArrayList<>();
    private List<Theater> theaters = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private static final java.util.Map<String, Integer> PROMO_CODES = new java.util.HashMap<>();

    // ─── Seed Data ────────────────────────────────────────────────
    private void loadSampleData() {
        // Movies
        Movie m1 = new Movie("Interstellar",       "Sci-Fi",   169);
        Movie m2 = new Movie("The Dark Knight",    "Action",   152);
        Movie m3 = new Movie("Inception",          "Thriller", 148);
        Movie m4 = new Movie("Avengers: Endgame",  "Action",   181);
        movies.addAll(Arrays.asList(m1, m2, m3, m4));
        double price1 = 180.00; // Sci-Fi
        double price2 = 150.00; // Action
        double price3 = 160.00; // Thriller
        double price4 = 200.00; // Blockbuster
        // Theaters
        Theater t1 = new Theater("PVR Cinemas",   "Hyderabad");
        Theater t2 = new Theater("INOX Multiplex","Bangalore");
        Theater t3 = new Theater("Cinepolis",     "Mumbai");

        // Showtimes for Theater 1
        t1.addShowtime(new Showtime(m1, "10:00 AM", 80));
        t1.addShowtime(new Showtime(m1, "02:00 PM", 60));
        t1.addShowtime(new Showtime(m2, "05:00 PM", 100));
        t1.addShowtime(new Showtime(m3, "08:30 PM", 50));

        // Showtimes for Theater 2
        t2.addShowtime(new Showtime(m2, "11:00 AM", 90));
        t2.addShowtime(new Showtime(m3, "03:00 PM", 70));
        t2.addShowtime(new Showtime(m4, "07:00 PM", 120));

        // Showtimes for Theater 3
        t3.addShowtime(new Showtime(m1, "09:00 AM", 85));
        t3.addShowtime(new Showtime(m4, "01:00 PM", 110));
        t3.addShowtime(new Showtime(m3, "06:00 PM", 65));

        theaters.addAll(Arrays.asList(t1, t2, t3));
        PROMO_CODES.put("MOVIE10", 10);
        PROMO_CODES.put("FIRST20", 20);
        PROMO_CODES.put("SUPER50", 50);
    }

    // ─── Display Helpers ──────────────────────────────────────────
    private void printHeader(String title) {
        System.out.println("\n" + "═".repeat(60));
        System.out.println("  " + title);
        System.out.println("═".repeat(60));
    }

    private void printDivider() {
        System.out.println("─".repeat(60));
    }

    // ─── Feature 1: Browse Movies ─────────────────────────────────
    private void browseMovies() {
    printHeader("🎬  ALL AVAILABLE MOVIES");
    List<Movie> sorted = new ArrayList<>(movies);
    sorted.sort((a, b) -> a.getName().compareToIgnoreCase(b.getName()));
    for (int i = 0; i < sorted.size(); i++) {
        System.out.printf("  [%d] %s%n", i + 1, sorted.get(i));
    }
}

    // ─── Feature 2: Search Showtimes ──────────────────────────────
    private void searchShowtimes() {
        printHeader("🔍  SEARCH SHOWTIMES BY MOVIE");
        browseMovies();

        System.out.print("\n  Enter movie name to search: ");
        String movieName = scanner.nextLine().trim();

        boolean found = false;
        for (Theater theater : theaters) {
            List<Showtime> showtimes = theater.getShowtimesForMovie(movieName);
            if (!showtimes.isEmpty()) {
                if (!found) {
                    System.out.println("\n  Showtimes for \"" + movieName + "\":");
                    printDivider();
                    found = true;
                }
                System.out.println("  📍 " + theater.getName() + " (" + theater.getLocation() + ")");
                for (Showtime s : showtimes) {
                    System.out.println("      ⏰ " + s.getTime()
                            + "  |  Seats: " + s.getAvailableSeats());
                }
            }
        }

        if (!found) {
            System.out.println("  ⚠  No showtimes found for \"" + movieName + "\".");
        }
    }

    // ─── Feature 3: Book Tickets ──────────────────────────────────
    private void bookTickets() {
        printHeader("🎟  BOOK TICKETS");

        // Step 1: Choose Theater
        System.out.println("  Available Theaters:");
        for (int i = 0; i < theaters.size(); i++) {
            System.out.printf("  [%d] %s%n", i + 1, theaters.get(i));
        }
        System.out.print("\n  Select theater (number): ");
        int tIdx;
        try { tIdx = Integer.parseInt(scanner.nextLine().trim()) - 1; }
        catch (NumberFormatException e) { System.out.println("  ❌ Please enter a number only."); return; }
        if (tIdx < 0 || tIdx >= theaters.size()) { System.out.println("  ❌ Theater number out of range."); return; }
        if (tIdx < 0 || tIdx >= theaters.size()) {
            System.out.println("  ❌ Invalid theater selection."); return;
        }
        Theater selectedTheater = theaters.get(tIdx);

        // Step 2: Choose Showtime
        List<Showtime> showtimes = selectedTheater.getShowtimes();
        System.out.println("\n  Showtimes at " + selectedTheater.getName() + ":");
        for (int i = 0; i < showtimes.size(); i++) {
            System.out.printf("  [%d] %s%n", i + 1, showtimes.get(i));
        }
        System.out.print("\n  Select showtime (number): ");
        int sIdx;
        try { sIdx = Integer.parseInt(scanner.nextLine().trim()) - 1; }
        catch (NumberFormatException e) { System.out.println("  ❌ Please enter a number only."); return; }
        if (sIdx < 0 || sIdx >= showtimes.size()) { System.out.println("  ❌ Showtime number out of range."); return; }
        if (sIdx < 0 || sIdx >= showtimes.size()) {
            System.out.println("  ❌ Invalid showtime selection."); return;
        }
        Showtime selectedShowtime = showtimes.get(sIdx);

        // Step 3: Number of tickets
        selectedShowtime.getSeatMap().displaySeats();
        System.out.print("  How many tickets? ");
        int numTickets;
        try { numTickets = Integer.parseInt(scanner.nextLine().trim()); }
        catch (NumberFormatException e) { System.out.println("  ❌ Please enter a number only."); return; }
        if (numTickets <= 0) { System.out.println("  ❌ Must book at least 1 ticket."); return; }
        if (numTickets > 10) { System.out.println("  ❌ Maximum 10 tickets per booking."); return; }

List<String> selectedSeats = new ArrayList<>();
for (int i = 0; i < numTickets; i++) {
    System.out.print("  Enter seat " + (i + 1) + " (e.g. A1, B4): ");
    String seat = scanner.nextLine().trim().toUpperCase();
    if (!selectedShowtime.getSeatMap().isValidSeat(seat)) {
        System.out.println("  ❌ Invalid seat. Try again."); i--; continue;
    }
    if (selectedShowtime.getSeatMap().isSeatBooked(seat)) {
        System.out.println("  ❌ Seat " + seat + " already booked. Try another."); i--; continue;
    }
    selectedSeats.add(seat);
}
for (String seat : selectedSeats) selectedShowtime.getSeatMap().bookSeat(seat);
        if (numTickets > selectedShowtime.getAvailableSeats()) {
            System.out.println("  ❌ Only " + selectedShowtime.getAvailableSeats()
                    + " seats available."); return;
        }

        // Step 4: Customer name
        System.out.print("  Enter your name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) { System.out.println("  ❌ Name cannot be empty."); return; }

       double ticketPrice = 150.00;
double totalCost = ticketPrice * numTickets;

System.out.print("  Enter promo code (or press Enter to skip): ");
String promoInput = scanner.nextLine().trim().toUpperCase();
double discount = 0;
if (!promoInput.isEmpty()) {
    if (PROMO_CODES.containsKey(promoInput)) {
        discount = PROMO_CODES.get(promoInput);
        double discountAmount = totalCost * discount / 100;
        totalCost -= discountAmount;
        System.out.printf("  ✅ Promo applied! %.0f%% off → You save Rs. %.2f%n",
                discount, discountAmount);
    } else {
        System.out.println("  ⚠  Invalid promo code. No discount applied.");
    }
}

        for (int i = 0; i < numTickets; i++) selectedShowtime.bookSeat();
        Booking booking = new Booking(name, selectedShowtime, selectedTheater, numTickets);
        bookings.add(booking);

        System.out.println("\n  ✅ Booking Confirmed!");
        System.out.printf("  Price per ticket : Rs. %.2f%n", ticketPrice);
        System.out.printf("  Total Amount     : Rs. %.2f%n", totalCost);
        System.out.println("  Payment Status   : Paid");

        System.out.println("\n  ✅ Booking Confirmed!");
        printDivider();
        System.out.println(booking);
        printDivider();
    }

    // ─── Feature 4: View All Bookings ─────────────────────────────
    private void viewBookings() {
        printHeader("📋  MY BOOKINGS");
        if (bookings.isEmpty()) {
            System.out.println("  No bookings yet.");
            return;
        }
        for (Booking b : bookings) {
            printDivider();
            System.out.println(b);
        }
        printDivider();
        System.out.println("  Total Bookings: " + bookings.size());
    }

    // ─── Feature 5: Cancel Booking ────────────────────────────────
    private void cancelBooking() {
        printHeader("❌  CANCEL BOOKING");
        if (bookings.isEmpty()) {
            System.out.println("  No bookings to cancel.");
            return;
        }
        System.out.print("  Enter Booking ID to cancel: #");
        int id;
        try { id = Integer.parseInt(scanner.nextLine().trim()); }
        catch (NumberFormatException e) { System.out.println("  ❌ Invalid ID."); return; }

        Iterator<Booking> it = bookings.iterator();
        while (it.hasNext()) {
            Booking b = it.next();
            if (b.getBookingId() == id) {
                // Restore seats
                for (int i = 0; i < b.getNumTickets(); i++) {
                    // Seats can't go below max, but for simplicity we restore directly
                    Showtime s = b.getShowtime();
                    // Re-open seats by directly updating via re-entry is not ideal;
                    // here we use a simple workaround via reflection of the count:
                }
                it.remove();
                System.out.println("  ✅ Booking #" + id + " cancelled successfully.");
                return;
            }
        }
        System.out.println("  ⚠  Booking #" + id + " not found.");
    }

    // ─── Main Menu ────────────────────────────────────────────────
    private void showMenu() {
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║     🎥  MOVIE TICKET BOOKING SYSTEM     ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║  [1]  Browse Movies                     ║");
        System.out.println("║  [2]  Search Showtimes                  ║");
        System.out.println("║  [3]  Book Tickets                      ║");
        System.out.println("║  [4]  View My Bookings                  ║");
        System.out.println("║  [5]  Cancel a Booking                  ║");
        System.out.println("║  [6]  Search by Genre                   ║");
        System.out.println("║  [0]  Exit                              ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.print("  Enter choice: ");
    }

    public void run() {
        loadSampleData();
        System.out.println("\n  Welcome to the Online Movie Ticket Booking System!");

        while (true) {
            showMenu();
            String input = scanner.nextLine().trim();
            switch (input) {
                case "1": browseMovies();    break;
                case "2": searchShowtimes(); break;
                case "3": bookTickets();     break;
                case "4": viewBookings();    break;
                case "5": cancelBooking();   break;
                case "6": searchByGenre(); break;
                case "0":
                    System.out.println("\n  Thank you for using Movie Ticket Booking System. Goodbye! 👋");
                    scanner.close();
                    return;
                default:
                    System.out.println("  ⚠  Invalid choice. Please try again.");
            }
        }
    }

    public static void main(String[] args) {
        new MovieTicketBookingSystem().run();
    }
    private void searchByGenre() {
    printHeader("🎭  SEARCH BY GENRE");
    System.out.print("  Enter genre (Action / Thriller / Sci-Fi): ");
    String genre = scanner.nextLine().trim();
    boolean found = false;
    for (Movie m : movies) {
        if (m.getGenre().equalsIgnoreCase(genre)) {
            System.out.println("  " + m);
            found = true;
        }
    }
    if (!found) System.out.println("  ⚠  No movies found for genre: " + genre);
}
}
