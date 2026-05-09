package com.movieticketbooking;
 
import java.util.*;
import java.io.*;
 
public class MovieTicketBookingSystem {
 
    private List<Movie> movies = new ArrayList<>();
    private List<Theater> theaters = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private static final Map<String, Integer> PROMO_CODES = new HashMap<>();
    private UserManager userManager = new UserManager();
 
    // ─── Seed Data ────────────────────────────────────────────────
    private void loadSampleData() {
        Movie m1 = new Movie("Interstellar",      "Sci-Fi",   169);
        Movie m2 = new Movie("The Dark Knight",   "Action",   152);
        Movie m3 = new Movie("Inception",         "Thriller", 148);
        Movie m4 = new Movie("Avengers: Endgame", "Action",   181);
        movies.addAll(Arrays.asList(m1, m2, m3, m4));
 
        Theater t1 = new Theater("PVR Cinemas",    "Hyderabad");
        Theater t2 = new Theater("INOX Multiplex", "Bangalore");
        Theater t3 = new Theater("Cinepolis",      "Mumbai");
 
        t1.addShowtime(new Showtime(m1, "10:00 AM", 80));
        t1.addShowtime(new Showtime(m1, "02:00 PM", 60));
        t1.addShowtime(new Showtime(m2, "05:00 PM", 100));
        t1.addShowtime(new Showtime(m3, "08:30 PM", 50));
 
        t2.addShowtime(new Showtime(m2, "11:00 AM", 90));
        t2.addShowtime(new Showtime(m3, "03:00 PM", 70));
        t2.addShowtime(new Showtime(m4, "07:00 PM", 120));
 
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
        Showtime selectedShowtime = showtimes.get(sIdx);
 
        // Step 3: Show seat map and pick seats
        selectedShowtime.getSeatMap().displaySeats();
        System.out.print("  How many tickets? ");
        int numTickets;
        try { numTickets = Integer.parseInt(scanner.nextLine().trim()); }
        catch (NumberFormatException e) { System.out.println("  ❌ Please enter a number only."); return; }
        if (numTickets <= 0) { System.out.println("  ❌ Must book at least 1 ticket."); return; }
        if (numTickets > 10) { System.out.println("  ❌ Maximum 10 tickets per booking."); return; }
        if (numTickets > selectedShowtime.getAvailableSeats()) {
            System.out.println("  ❌ Only " + selectedShowtime.getAvailableSeats() + " seats available."); return;
        }
 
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
 
        // Step 4: Customer name
        System.out.print("  Enter your name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) { System.out.println("  ❌ Name cannot be empty."); return; }
 
        // Step 5: Promo code
        double ticketPrice = 150.00;
        double totalCost = ticketPrice * numTickets;
 
        System.out.print("  Enter promo code (or press Enter to skip): ");
        String promoInput = scanner.nextLine().trim().toUpperCase();
        if (!promoInput.isEmpty()) {
            if (PROMO_CODES.containsKey(promoInput)) {
                double discount = PROMO_CODES.get(promoInput);
                double discountAmount = totalCost * discount / 100;
                totalCost -= discountAmount;
                System.out.printf("  ✅ Promo applied! %.0f%% off → You save Rs. %.2f%n",
                        discount, discountAmount);
            } else {
                System.out.println("  ⚠  Invalid promo code. No discount applied.");
            }
        }
 
        // Step 6: Payment
        printHeader("💳  PAYMENT");
        System.out.println("  Select Payment Method:");
        System.out.println("  [1] Credit / Debit Card");
        System.out.println("  [2] UPI");
        System.out.println("  [3] Wallet");
        System.out.print("\n  Enter choice: ");
        String payChoice = scanner.nextLine().trim();
 
        Payment.PaymentMethod method;
        switch (payChoice) {
            case "1": method = Payment.PaymentMethod.CARD;   break;
            case "2": method = Payment.PaymentMethod.UPI;    break;
            case "3": method = Payment.PaymentMethod.WALLET; break;
            default:  method = Payment.PaymentMethod.CARD;
        }
 
        switch (method) {
            case CARD:
                System.out.print("  Enter card number (16 digits): ");
                String card = scanner.nextLine().trim();
                if (card.length() != 16) {
                    System.out.println("  ⚠  Invalid card number. Defaulting to test card.");
                }
                break;
            case UPI:
                System.out.print("  Enter UPI ID (e.g. name@upi): ");
                scanner.nextLine();
                break;
            case WALLET:
                System.out.println("  Using wallet balance...");
                break;
        }
 
        System.out.println("\n  Processing payment...");
        Payment payment = new Payment(method, totalCost);
        payment.process();
 
        if (payment.getStatus() == Payment.PaymentStatus.FAILED) {
            System.out.println("  ❌ Payment failed! Please try again.");
            return;
        }
 
        // Step 7: Confirm booking
        for (String seat : selectedSeats) selectedShowtime.getSeatMap().bookSeat(seat);
        for (int i = 0; i < numTickets; i++) selectedShowtime.bookSeat();
 
        Booking booking = new Booking(name, selectedShowtime, selectedTheater, numTickets);
        booking.setPayment(payment);
        bookings.add(booking);
 
        System.out.println("\n  ✅ Booking Confirmed!");
        printDivider();
        System.out.println(booking);
        System.out.printf("  Price per ticket : Rs. %.2f%n", ticketPrice);
        System.out.println(payment);
        System.out.println("\n  🎟  Please collect your tickets at the counter.");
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
                it.remove();
                System.out.println("  ✅ Booking #" + id + " cancelled successfully.");
                return;
            }
        }
        System.out.println("  ⚠  Booking #" + id + " not found.");
    }
 
    // ─── Feature 6: Search by Genre ───────────────────────────────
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
 
    // ─── Feature 7: Save Bookings ─────────────────────────────────
    private void saveBookings() {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("bookings.dat"))) {
            oos.writeObject(bookings);
            System.out.println("  ✅ Bookings saved successfully.");
        } catch (IOException e) {
            System.out.println("  ❌ Error saving bookings: " + e.getMessage());
        }
    }
 
    @SuppressWarnings("unchecked")
    private void loadBookings() {
        File file = new File("bookings.dat");
        if (!file.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(file))) {
            bookings = (List<Booking>) ois.readObject();
            System.out.println("  ✅ " + bookings.size() + " booking(s) loaded.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("  ⚠  Could not load bookings.");
        }
    }
    private boolean handleLogin() {
    printHeader("🔐  LOGIN / REGISTER");
    System.out.println("  [1] Login");
    System.out.println("  [2] Register");
    System.out.println("  [0] Exit");
    System.out.print("\n  Enter choice: ");
    String choice = scanner.nextLine().trim();

    if (choice.equals("0")) return false;

    System.out.print("  Username: ");
    String username = scanner.nextLine().trim();
    System.out.print("  Password: ");
    String password = scanner.nextLine().trim();

    if (choice.equals("2")) {
        if (userManager.register(username, password)) {
            System.out.println("  ✅ Registered successfully! Please login.");
        } else {
            System.out.println("  ❌ Username already exists.");
        }
        return handleLogin();
    }

    if (userManager.login(username, password)) {
        System.out.println("  ✅ Welcome, " + username + "! Role: "
                + userManager.getLoggedInUser().getRole());
        return true;
    } else {
        System.out.println("  ❌ Invalid username or password.");
        return handleLogin();
    }
}

private void adminPanel() {
    printHeader("⚙️   ADMIN PANEL");
    System.out.println("  [1] View all users");
    System.out.println("  [2] Add a new movie");
    System.out.println("  [3] Remove a movie");
    System.out.println("  [0] Back to main menu");
    System.out.print("\n  Enter choice: ");
    String choice = scanner.nextLine().trim();

    switch (choice) {
        case "1":
            System.out.println("\n  All registered users:");
            printDivider();
            for (User u : userManager.getAllUsers().values()) {
                System.out.println("  " + u);
            }
            break;
        case "2":
            System.out.print("  Movie name : ");
            String name = scanner.nextLine().trim();
            System.out.print("  Genre      : ");
            String genre = scanner.nextLine().trim();
            System.out.print("  Duration   : ");
            int dur;
            try { dur = Integer.parseInt(scanner.nextLine().trim()); }
            catch (NumberFormatException e) {
                System.out.println("  ❌ Invalid duration."); return;
            }
            movies.add(new Movie(name, genre, dur));
            System.out.println("  ✅ Movie \"" + name + "\" added successfully!");
            break;
        case "3":
            browseMovies();
            System.out.print("  Enter movie name to remove: ");
            String remove = scanner.nextLine().trim();
            boolean removed = movies.removeIf(
                    m -> m.getName().equalsIgnoreCase(remove));
            System.out.println(removed
                    ? "  ✅ Movie removed successfully."
                    : "  ⚠  Movie not found.");
            break;
        case "0": return;
        default: System.out.println("  ⚠  Invalid choice.");
    }
}

private void viewMyBookings() {
    printHeader("📋  MY BOOKINGS");
    String currentUser = userManager.getLoggedInUser().getUsername();
    boolean found = false;
    for (Booking b : bookings) {
        if (b.getCustomerName().equalsIgnoreCase(currentUser)) {
            printDivider();
            System.out.println(b);
            found = true;
        }
    }
    if (!found) System.out.println("  No bookings found for " + currentUser + ".");
    else printDivider();
}
 
    // ─── Main Menu ────────────────────────────────────────────────
    private void showMenu() {
    String user = userManager.getLoggedInUser().getUsername();
    boolean admin = userManager.isAdmin();
    System.out.println("\n╔══════════════════════════════════════════╗");
    System.out.printf ("║     🎥  WELCOME %-24s║%n", user.toUpperCase());
    System.out.println("╠══════════════════════════════════════════╣");
    System.out.println("║  [1]  Browse Movies                     ║");
    System.out.println("║  [2]  Search Showtimes                  ║");
    System.out.println("║  [3]  Book Tickets                      ║");
    System.out.println("║  [4]  My Bookings                       ║");
    System.out.println("║  [5]  Cancel a Booking                  ║");
    System.out.println("║  [6]  Search by Genre                   ║");
    System.out.println("║  [7]  Save Bookings                     ║");
    if (admin)
    System.out.println("║  [8]  Admin Panel                       ║");
    System.out.println("║  [9]  Logout                            ║");
    System.out.println("║  [0]  Exit                              ║");
    System.out.println("╚══════════════════════════════════════════╝");
    System.out.print("  Enter choice: ");
}
 
public void run() {
    loadSampleData();
    loadBookings();
    System.out.println("\n  Welcome to the Online Movie Ticket Booking System!");

    if (!handleLogin()) return;

    while (true) {
        showMenu();
        String input = scanner.nextLine().trim();
        switch (input) {
            case "1": browseMovies();    break;
            case "2": searchShowtimes(); break;
            case "3": bookTickets();     break;
            case "4": viewMyBookings();  break;
            case "5": cancelBooking();   break;
            case "6": searchByGenre();   break;
            case "7": saveBookings();    break;
            case "8":
                if (userManager.isAdmin()) adminPanel();
                else System.out.println("  ❌ Admin access only.");
                break;
            case "9":
                userManager.logout();
                System.out.println("  👋 Logged out successfully.");
                if (!handleLogin()) return;
                break;
            case "0":
                System.out.println("\n  Goodbye! 👋");
                scanner.close();
                return;
            default:
                System.out.println("  ⚠  Invalid choice.");
        }
    }
}
 
    public static void main(String[] args) {
        new MovieTicketBookingSystem().run();
    }
}