package hotel.booking.guest;

import java.io.*;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;

import hotel.booking.Booking;
import hotel.booking.BookingCSV;

public class GuestManager {

    private List<Guest> guests = new ArrayList<>();
    private BookingCSV storage; 
    private final String FILE_NAME = "guests.csv";
//    private int nextGuestId = 1000;

  /*  public GuestManager() {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            storage.loadGuests();
        } else {
            saveGuests();
        }
    } */
    
    public GuestManager() {
        storage = new BookingCSV(); // IMPORTANT: initialize storage

        File file = new File(FILE_NAME);

        if (file.exists()) {
            try {
                guests = storage.loadGuests(FILE_NAME);
            } catch (IOException e) {
                e.printStackTrace();
                guests = new ArrayList<>();
            }
        } else {
            guests = new ArrayList<>();
            saveGuests();
        }
    }

    // Add a new guest
    public Guest addGuest(String name, String contactNumber, String email, String personalID, String password) {

        if (findGuestByEmail(email) != null) {
            System.out.println("Guest with this email already exists.");
            return null;
        }

        Guest guest = new Guest( name, contactNumber, email, personalID);

        if (password != null && !password.isEmpty()) {
            guest.setPassword(hashPassword(password));
        }

        guests.add(guest);
        saveGuests();
        return guest;
    }

    
    // validate password
    public boolean validatePassword(Guest guest, String inputPassword) {
        String hashedInput = hashPassword(inputPassword);
        return hashedInput.equals(guest.getPassword());
    }
    
    
    // Find guest by email
    public Guest findGuestByEmail(String email) {
        for (Guest g : guests) {
            if (g.getEmail().equalsIgnoreCase(email)) {
                return g;
            }
        }
        return null;
    }

    // Find guest by ID
    public Guest findGuestById(int id) {
        for (Guest g : guests) {
            if (g.getGuestId() == id) {
                return g;
            }
        }
        return null;
    }

    // Update password
    public boolean updatePassword(int guestId, String newPassword) {
        Guest guest = findGuestById(guestId);
        if (guest == null) return false;

        guest.setPassword(hashPassword(newPassword));
        saveGuests();
        return true;
    }

    // Verify login
    public boolean verifyLogin(String email, String password) {
        Guest guest = findGuestByEmail(email);
        if (guest == null || guest.getPassword() == null) return false;

        return guest.getPassword().equals(hashPassword(password));
    }

    public void awardLoyaltyPoints(Booking booking) {

        if (!booking.isPaid()) {
            System.out.println("Cannot award points: booking has not been paid.");
            return;
        }

        long nights = booking.getStayDuration();

        // 100 points per night
        int points = (int) (nights * 100);

        Guest guest = booking.getGuest();
        guest.addLoyaltyPoints(points);

        System.out.println(points + " loyalty points awarded to " + guest.getName());
        System.out.println("New tier: " + guest.getLoyaltyTier());

        saveGuests(); // keep CSV updated
    }
    // Add loyalty points
	/*
	 * public void awardLoyaltyPoints(Guest guest, long points) { if (guest == null)
	 * return; guest.addLoyaltyPoints((int) points); saveGuests(); }
	 */
    // Save guests to CSV
    public void saveGuests() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {

            pw.println("guestId,name,contactNumber,email,personalID,loyaltyPoints,loyaltyTier,password");

            for (Guest g : guests) {
                pw.println(
                    g.getGuestId() + "," +
                    g.getName() + "," +
                    g.getContactNumber() + "," +
                    g.getEmail() + "," +
                    g.getPersonalId() + "," +
                    g.getLoyaltyPoints() + "," +
                    g.getLoyaltyTier() + "," +
                    (g.getPassword() == null ? "" : g.getPassword())
                );
            }

        } catch (IOException e) {
            System.out.println("Error saving guests: " + e.getMessage());
        }
    }

	/*
	 * // Load guests from CSV private void loadGuests() { try (BufferedReader br =
	 * new BufferedReader(new FileReader(FILE_NAME))) {
	 * 
	 * br.readLine(); // skip header String line;
	 * 
	 * while ((line = br.readLine()) != null) { String[] parts = line.split(",");
	 * 
	 * if (parts.length >= 8) { int id = Integer.parseInt(parts[0]);
	 * 
	 * Guest g = new Guest( id, parts[1], parts[2], parts[3], parts[4] );
	 * 
	 * int points = Integer.parseInt(parts[5]); g.addLoyaltyPoints(points);
	 * 
	 * g.setLoyaltyTier(parts[6]); g.setPassword(parts[7]);
	 * 
	 * guests.add(g);
	 * 
	 * if (id >= nextGuestId) { nextGuestId = id + 1; } } }
	 *

        } catch (IOException e) {
            System.out.println("Error loading guests: " + e.getMessage());
        }
    }

    public List<Guest> getGuests() {
        return guests;
    } */

    // Simple SHA-256 hashing method following research
    
    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashed = md.digest(password.getBytes("UTF-8"));

            StringBuilder sb = new StringBuilder();
            for (byte b : hashed) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();

        } catch (Exception e) {
            throw new RuntimeException("Error hashing password", e);
        }
    }
    
    
    
}

