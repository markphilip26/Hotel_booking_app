package hotel.booking.manager;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

import hotel.booking.Booking;


public class ReportManager {

    private List<Booking> bookings;

    public ReportManager(List<Booking> bookings) { this.bookings = bookings; }

    public List<Booking> getBookings() { return bookings; }
    
    
    // Top ten visiting guests
    
    public void showTopVisitors() {
    	// create a list array to store the counts for each guest ID
        List<Integer> visitCounts = new ArrayList<>();

        for (Booking b : bookings) {
            int id = b.getGuest().getGuestId();
            int index = id - 1000; // minus 1000 to get to base ID (easier to iterate through etc)

            while (visitCounts.size() <= index) {
                visitCounts.add(0);
            }

            visitCounts.set(index, visitCounts.get(index) + 1);
        }

        List<int[]> rows = new ArrayList<>();

        for (int i = 0; i < visitCounts.size(); i++) {
            rows.add(new int[]{1000 + i, visitCounts.get(i)});
        }

        // now sorting in descending order to get rank
        rows.sort((a, b) -> Integer.compare(b[1], a[1]));

        System.out.println("\nTop 10 Most Frequent Visitors:");
        for (int i = 0; i < Math.min(10, rows.size()); i++) {
            int[] entry = rows.get(i);
            System.out.println("Guest " + entry[0] + " — " + entry[1] + " visits");
        }
    }

    // TOP 10 HIGHEST PAYING GUESTS
    public void showTopPayments() {

        List<Double> paymentTotals = new ArrayList<>();

        for (Booking b : bookings) {
            int id = b.getGuest().getGuestId();
            int index = id - 1000;

            while (paymentTotals.size() <= index) {
                paymentTotals.add(0.0);
            }

            paymentTotals.set(index, paymentTotals.get(index) + b.getPaymentAmount());
        }

        List<double[]> rows = new ArrayList<>();

        for (int i = 0; i < paymentTotals.size(); i++) {
            rows.add(new double[]{1000 + i, paymentTotals.get(i)});
        }

        rows.sort((a, b) -> Double.compare(b[1], a[1]));

        System.out.println("\nTop 10 Highest Paying Guests:");
        for (int i = 0; i < Math.min(10, rows.size()); i++) {
            double[] entry = rows.get(i);
            System.out.println("Guest " + (int) entry[0] + " — £" + entry[1]);
        }
    }

    // MOST POPULAR ROOM NUMBERS
    
    public void showPopularRooms() {

        List<Integer> roomCounts = new ArrayList<>();

        for (Booking b : bookings) {
            int room = b.getRoom().getRoomNumber();   // e.g., 1–100
            int index = room - 1;           // convert to 0–99

            while (roomCounts.size() <= index) {
                roomCounts.add(0);
            }

            roomCounts.set(index, roomCounts.get(index) + 1);
        }

        List<int[]> rows = new ArrayList<>();

        for (int i = 0; i < roomCounts.size(); i++) {
            rows.add(new int[]{i + 1, roomCounts.get(i)});
        }

        rows.sort((a, b) -> Integer.compare(b[1], a[1]));

        System.out.println("\nTop 10 Most Popular Rooms:");
        for (int i = 0; i < Math.min(10, rows.size()); i++) {
            int[] entry = rows.get(i);
            System.out.println("Room " + entry[0] + " — " + entry[1] + " bookings");
        }
    }

    // MOST POPULAR ROOM TYPES
    
    public int typeToNumber(String type) {
        switch (type.toLowerCase()) {
            case "economy": return 1;
            case "standard": return 2;
            case "luxury": return 3;
            default: return 0;
        }
    }
    
    // Method to reverse
    public static String numberToType(int number) {
        switch (number) {
            case 1: return "Economy";
            case 2: return "Standard";
            case 3: return "Luxury";
            default: return "Unknown";
        }
    }
    
    // Method to show popular room types:
    public void showPopularRoomTypes() {
        List<Integer> typeCounts = new ArrayList<>();

        // Count occurrences of each room type
        for (Booking b : bookings) {
            int typeNum = typeToNumber(b.getRoom().getRoomType());
            int index = typeNum - 1;

            while (typeCounts.size() <= index) {
                typeCounts.add(0);
            }

            typeCounts.set(index, typeCounts.get(index) + 1);
        }

        // Build rows: [typeNumber, count]
        List<int[]> rows = new ArrayList<>();
        for (int i = 0; i < typeCounts.size(); i++) {
            rows.add(new int[]{i + 1, typeCounts.get(i)});
        }

        // Sort by popularity (descending)
        rows.sort((a, b) -> Integer.compare(b[1], a[1]));

        System.out.println("\nMost Popular Room Types:");

        // Convert number → string before printing
        for (int[] entry : rows) {
            String typeName = numberToType(entry[0]);
            System.out.println(typeName + " — " + entry[1] + " bookings");
        }
    }
    
    // occupancy rate for given timeframe
    public double calculateOccupancy(LocalDate start, LocalDate end) {

        int roomsBooked = 0;

        for (Booking b : bookings) {
            LocalDate bstart = b.getCheckInDate();
            LocalDate bend = b.getCheckOutDate();

            boolean overlaps =
                    !bstart.isAfter(end) && !bend.isBefore(start);

            if (overlaps) {
                roomsBooked++;
            }
        }

        long days = ChronoUnit.DAYS.between(start, end) + 1;
        long totalRoomDays = 100 * days;

        return (double) roomsBooked / totalRoomDays;
    }
}
