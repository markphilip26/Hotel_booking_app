
package hotel.booking;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.time.format.DateTimeFormatter;
import java.util.Map;
// import java.util.HashMap;

import hotel.booking.guest.Guest;
import hotel.booking.staff.Room;
import hotel.booking.manager.Staff;

public class BookingCSV {

	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    // CSV escaping helper
    private String csv(String value) {
        if (value == null) value = "";
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }

    // SAVE BOOKINGS 23
    public void saveBookings(List<Booking> bookings, String fileName) throws IOException {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        // Validate before writing
        for (Booking bk : bookings) {
            if (bk.getGuest() == null) {
                throw new IllegalStateException(
                    "Cannot save bookings: booking " + bk.getBookingId() +
                    " has no guest assigned."
                );
            }
            if (bk.getRoom() == null) {
                throw new IllegalStateException(
                    "Cannot save bookings: booking " + bk.getBookingId() +
                    " has no room assigned."
                );
            }
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {

            writer.write(
                "bookingId,guestId,checkInDate,checkOutDate," +
                "roomNumber,roomType,roomPrice,paymentAmount,active,paid"
            );
            writer.newLine();

            for (Booking b : bookings) {

                Guest g = b.getGuest();
                Room r = b.getRoom();

                String checkInDate  = b.getCheckInDate().format(formatter);
                String checkOutDate = b.getCheckOutDate().format(formatter);

                writer.write(
                    csv(String.valueOf(b.getBookingId())) + "," +
                    csv(String.valueOf(g.getGuestId())) + "," +
                    csv(checkInDate) + "," +
                    csv(checkOutDate) + "," +
                    csv(String.valueOf(r.getRoomNumber())) + "," +
                    csv(r.getRoomType()) + "," +
                    csv(String.valueOf(r.getRoomPrice())) + "," +
                    csv(String.valueOf(b.getPaymentAmount())) + "," +
                    csv(String.valueOf(b.isActive())) + "," +
                    csv(String.valueOf(b.isPaid()))
                );

                writer.newLine();
            }
        }
    }   

    
    
    
   /* public void saveBookings(List<Booking> bookings, String fileName) throws IOException {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        // Validate all bookings before writing anything
        for (Booking bk : bookings) {
            if (bk.getGuest() == null) {
                throw new IllegalStateException(
                    "Cannot save bookings: booking " + bk.getBookingId() +
                    " has no guest assigned."
                );
            }
            if (bk.getRoom() == null) {
                throw new IllegalStateException(
                    "Cannot save bookings: booking " + bk.getBookingId() +
                    " has no room assigned."
                );
            }
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {

            writer.write("bookingId,guestId,name,contact,email,personalID,loyaltyPoints,loyaltyTier,"
                       + "checkInDate,checkOutDate,roomNumber,roomType,roomPrice,paymentAmount,active,paid");
            writer.newLine();

            for (Booking b : bookings) {

                Guest g = b.getGuest();
                Room r = b.getRoom();

                String checkInDate  = b.getCheckInDate().format(formatter);
                String checkOutDate = b.getCheckOutDate().format(formatter);

                writer.write(
                    csv(String.valueOf(b.getBookingId())) + "," +
                    csv(String.valueOf(g.getGuestId())) + "," +
                    csv(g.getName()) + "," +
                    csv(g.getContactNumber()) + "," +
                    csv(g.getEmail()) + "," +
                    csv(g.getPersonalId()) + "," +
                    csv(String.valueOf(g.getLoyaltyPoints())) + "," +
                    csv(g.getLoyaltyTier()) + "," +
                    csv(checkInDate) + "," +
                    csv(checkOutDate) + "," +
                    csv(String.valueOf(r.getRoomNumber())) + "," +
                    csv(r.getRoomType()) + "," +
                    csv(String.valueOf(r.getRoomPrice())) + "," +
                    csv(String.valueOf(b.getPaymentAmount())) + "," +
                    csv(String.valueOf(b.isActive())) + "," +
                    csv(String.valueOf(b.isPaid()))
                );

                writer.newLine();
            }
        }
    }
   public void saveBookings(List<Booking> bookings, String fileName) throws IOException {
		
		 for (Booking bk : bookings) { if (bk.getGuest() == null) { throw new
		   IllegalStateException( "Cannot save bookings: booking " + bk.getBookingId() +
		  " has no guest assigned." ); }
		 
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {

        	writer.write("bookingId,guestId,name,contact,email,personalID,loyaltyPoints,loyaltyTier,checkInDate,checkOutDate,roomNumber,roomType,roomPrice,paymentAmount,active,paid");
            writer.newLine();
            
           // writer.newLine(checkOutDate.format(formatter));
            
            for (Booking b : bookings) {

                Guest g = b.getGuest();
                Room r = b.getRoom();
                String checkInDate = b.getCheckInDate().format(formatter);
                String checkOutDate = b.getCheckOutDate().format(formatter);
            
            
                writer.write(
                	    csv(String.valueOf(b.getBookingId())) + "," +
                	    csv(String.valueOf(g.getGuestId())) + "," +
                	    csv(g.getName()) + "," +
                	    csv(g.getContactNumber()) + "," +
                	    csv(g.getEmail()) + "," +
                	    csv(g.getPersonalId()) + "," +
                	    csv(String.valueOf(g.getLoyaltyPoints())) + "," +
                	    csv(g.getLoyaltyTier()) + "," +
                	    csv(checkInDate) + "," +
                	    csv(checkOutDate) + "," +
                	    csv(String.valueOf(r.getRoomNumber())) + "," +
                	    csv(r.getRoomType()) + "," +
                	    csv(String.valueOf(r.getRoomPrice())) + "," +   
                	    csv(String.valueOf(b.getPaymentAmount())) + "," + 
                	    csv(String.valueOf(b.isActive())) + "," +         
                	    csv(String.valueOf(b.isPaid()))                   
                	);
                	    
                writer.newLine();
            }
        }
      }
    }
 */
    
    // SAVE GUESTS 23
    public void saveGuests(List<Guest> guests, String fileName) throws IOException {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {

            writer.write("guestId,name,contactNumber,email,personalID,loyaltyPoints,loyaltyTier,password");
            writer.newLine();

            for (Guest g : guests) {
                if (g == null) continue;

                writer.write(
                    csv(String.valueOf(g.getGuestId())) + "," +
                    csv(g.getName()) + "," +
                    csv(g.getContactNumber()) + "," +   // ✔ updated
                    csv(g.getEmail()) + "," +
                    csv(g.getPersonalId()) + "," +
                    csv(String.valueOf(g.getLoyaltyPoints())) + "," +
                    csv(g.getLoyaltyTier()) + "," +
                    csv(g.getPassword())                // already hashed
                );

                writer.newLine();
            }
        }
    }
    
    // Save staff
    public void saveStaff(List<Staff> staff, String fileName) throws IOException {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {

            writer.write("staffId,name,contactNumber,email,password");
            writer.newLine();

            for (Staff g : staff) {
                if (g == null) continue;

                writer.write(
                    csv(String.valueOf(g.getStaffId())) + "," +
                    csv(g.getStaffName()) + "," +
                    csv(g.getStaffNumber()) + "," +   
                    csv(g.getStaffEmail()) + "," +
                    csv(g.getPassword())                // already hashed
                );

                writer.newLine();
            }
        }
    }
    
    
    // SAVE ROOMS
    public void saveRooms(List<Room> rooms, String fileName) throws IOException {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {

            writer.write("roomNumber,roomType");
            writer.newLine();

            for (Room r : rooms) {
                if (r == null) continue;

                writer.write(
                    csv(String.valueOf(r.getRoomNumber())) + "," +
                    csv(r.getRoomType()) + "," +
                    csv(String.valueOf(r.getRoomPrice()))
                );

                writer.newLine();
            }
        }
      
    }

    // Load guests first: NEW 23
    public List<Guest> loadGuests(String fileName) throws IOException {

        List<Guest> list = new ArrayList<>();
        File file = new File(fileName);

        if (!file.exists()) return list;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            reader.readLine(); // skip header
            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) continue;

                String[] f = parseCsvLine(line);
                if (f.length != 8) {
                    System.err.println("Skipping malformed guest line: " + line);
                    continue;
                }

                int guestId = Integer.parseInt(f[0]);
                String name = f[1];
                String contactNumber = f[2];   // ✔ updated
                String email = f[3];
                String personalID = f[4];
                int loyaltyPoints = Integer.parseInt(f[5]);
                String loyaltyTier = f[6];
                String password = f[7];

                Guest guest = new Guest(
                    guestId,
                    name,
                    contactNumber,   // ✔ updated
                    email,
                    personalID,
                    loyaltyPoints,
                    loyaltyTier,
                    password
                );

                list.add(guest);
            }
        }

        return list;
    }
    
    // Load staff 
    public List<Staff> loadStaff(String fileName) throws IOException {

        List<Staff> list = new ArrayList<>();
        File file = new File(fileName);

        if (!file.exists()) return list;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            reader.readLine(); // skip header
            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) continue;

                String[] f = parseCsvLine(line);
                if (f.length != 5) {
                    System.err.println("Skipping malformed staff line: " + line);
                    continue;
                }

                int staffId = Integer.parseInt(f[0]);
                String name = f[1];
                String contactNumber = f[2];   // ✔ updated
                String email = f[3];
                String password = f[7];

                Staff staff = new Staff(
                    staffId,
                    name,
                    contactNumber,   //
                    email,
                    password
                );

                list.add(staff);
            }
        }

        return list;
    }
    
 /*   public List<Guest> loadGuests(String fileName) throws IOException {

        List<Guest> list = new ArrayList<>();
        File file = new File(fileName);

        if (!file.exists()) return list;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            reader.readLine(); // skip header
            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) continue;

                String[] f = parseCsvLine(line);
                if (f.length != 8) continue;

                int guestId = Integer.parseInt(f[0]);
                String name = f[1];
                String contact = f[2];
                String email = f[3];
                String personalID = f[4];
                int loyaltyPoints = Integer.parseInt(f[5]);
                String loyaltyTier = f[6];
                String password = f[7]; // already hashed

                Guest guest = new Guest(
                    guestId,
                    name,
                    contact,
                    email,
                    personalID,
                    loyaltyPoints,
                    loyaltyTier,
                    password
                );

                list.add(guest);
            }
        }

        return list;
    } */ 
    // LOAD BOOKINGS
	/*
	 * public List<Booking> loadBookings(String fileName) throws IOException {
	 * DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
	 * 
	 * List<Booking> list = new ArrayList<>(); File file = new File(fileName);
	 * 
	 * if (!file.exists()) return list;
	 * 
	 * try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
	 * 
	 * reader.readLine(); // skip header String line;
	 * 
	 * while ((line = reader.readLine()) != null) {
	 * 
	 * if (line.trim().isEmpty()) continue;
	 * 
	 * String[] f = parseCsvLine(line); if (f.length != 16) continue;
	 * 
	 * int bookingId = Integer.parseInt(f[0]); int guestId = Integer.parseInt(f[1]);
	 * String name = f[2]; String contact = f[3]; String email = f[4]; String
	 * personalID = f[5]; int loyaltyPoints = Integer.parseInt(f[6]); String
	 * loyaltyTier = f[7];
	 * 
	 * LocalDate checkInDate = LocalDate.parse(f[8], formatter); LocalDate
	 * checkOutDate = LocalDate.parse(f[9], formatter);
	 * 
	 * int roomNumber = Integer.parseInt(f[10]); String roomType = f[11]; double
	 * roomPrice = Double.parseDouble(f[12]); double paymentAmount =
	 * Double.parseDouble(f[13]); boolean active = Boolean.parseBoolean(f[14]);
	 * boolean paid = Boolean.parseBoolean(f[15]);
	 * 
	 * 
	 * // REBUILD GUEST (new constructor requires personalID) Guest guest = new
	 * Guest(guestId, name, contact, email, personalID);
	 * guest.addLoyaltyPoints(loyaltyPoints); // restore points
	 * guest.setLoyaltyTier(loyaltyTier); // restore tier exactly
	 * 
	 * // REBUILD ROOM Room room = new Room(roomNumber, roomType, roomPrice);
	 * 
	 * // REBUILD BOOKING Booking booking = new Booking( bookingId, guest,
	 * checkInDate, checkOutDate, room, paymentAmount, active, paid );
	 * 
	 * list.add(booking); } }
	

        return list;
    }
 */
    
    
    // Load booking new **breaks when there is no booking for a guest!
    
/*    public List<Booking> loadBookings(String fileName, Map<Integer, Guest > guestMap) throws IOException {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        List<Booking> list = new ArrayList<>();
        File file = new File(fileName);

        if (!file.exists()) return list;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            reader.readLine(); // skip header
            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) continue;

                String[] f = parseCsvLine(line);
                if (f.length != 16) continue;

                int bookingId = Integer.parseInt(f[0]);

                // guestId may be missing or invalid
                int guestId;
                try {
                    guestId = Integer.parseInt(f[1]);
                } catch (Exception e) {
                    guestId = -1; // fallback
                }

                // Try to find existing Guest
                Guest guest = guestMap.get(guestId);

                if (guest == null) {
                    // Create minimal fallback Guest using booking CSV fields
                    guest = new Guest(
                        guestId <= 0 ? -1 : guestId,
                        f[2],  // name
                        f[3],  // contact
                        f[4],  // email
                        f[5]   // personalID
                    );

                    // Restore loyalty info from booking CSV
                    guest.addLoyaltyPoints(Integer.parseInt(f[6]));
                    guest.setLoyaltyTier(f[7]);

                    System.err.println("Warning: Booking " + bookingId +
                                       " references a guest not found in guestMap.");
                }

                LocalDate checkInDate = LocalDate.parse(f[8], formatter);
                LocalDate checkOutDate = LocalDate.parse(f[9], formatter);

                int roomNumber = Integer.parseInt(f[10]);
                String roomType = f[11];
                double roomPrice = Double.parseDouble(f[12]);
                double paymentAmount = Double.parseDouble(f[13]);
                boolean active = Boolean.parseBoolean(f[14]);
                boolean paid = Boolean.parseBoolean(f[15]);

                Room room = new Room(roomNumber, roomType, roomPrice);

                Booking booking = new Booking(
                    bookingId,
                    guest,
                    checkInDate,
                    checkOutDate,
                    room,
                    paymentAmount,
                    active,
                    paid
                );

                list.add(booking);
            }
        }

        return list;
    } */
    
    // NEW BOOOKING TO IGNORE GUESTS WITH NO BOOKING: 
  //  System.out.println("Loaded booking: guest=" + guest + ", room=" + room);

    public List<Booking> loadBookings(String fileName, Map<Integer, Guest> guestMap) throws IOException {
   // 	System.out.println("Loaded booking: guest=" + guest + ", room=" + room);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        List<Booking> list = new ArrayList<>();
        File file = new File(fileName);

        if (!file.exists()) return list;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            reader.readLine(); // skip header
            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) continue;

                String[] f = parseCsvLine(line);
                if (f.length != 10) {
                    System.err.println("Skipping malformed booking line: " + line);
                    continue;
                }

                int bookingId = Integer.parseInt(f[0]);
                int guestId   = Integer.parseInt(f[1]);

                Guest guest = guestMap.get(guestId);

                if (guest == null) {
                    System.err.println(
                        "Warning: Booking " + bookingId +
                        " references unknown guestId " + guestId +
                        ". Booking skipped."
                    );
                    continue;
                }

                LocalDate checkInDate  = LocalDate.parse(f[2], formatter);
                LocalDate checkOutDate = LocalDate.parse(f[3], formatter);

                int roomNumber = Integer.parseInt(f[4]);
                String roomType = f[5];
                double roomPrice = Double.parseDouble(f[6]);

                double paymentAmount = Double.parseDouble(f[7]);
                boolean active = Boolean.parseBoolean(f[8]);
                boolean paid   = Boolean.parseBoolean(f[9]);

                Room room = new Room(roomNumber, roomType, roomPrice);

                Booking booking = new Booking(
                    bookingId,
                    guest,
                    checkInDate,
                    checkOutDate,
                    room,
                    paymentAmount,
                    active,
                    paid
                );

                list.add(booking);
            }
        }

        return list;
    }
    
    
    
    
   /* public List<Booking> loadBookings(String fileName, Map<Integer, Guest> guestMap) throws IOException {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        List<Booking> list = new ArrayList<>();
        File file = new File(fileName);

        if (!file.exists()) return list;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            reader.readLine(); // skip header
            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) continue;

                String[] f = parseCsvLine(line);
                if (f.length != 16) {
                    System.err.println("Skipping malformed booking line: " + line);
                    continue;
                }

                int bookingId = Integer.parseInt(f[0]);
                int guestId   = Integer.parseInt(f[1]);

                // Look up the guest — do NOT create fallback guests
                Guest guest = guestMap.get(guestId);

                if (guest == null) {
                    System.err.println(
                        "Warning: Booking " + bookingId +
                        " references unknown guestId " + guestId +
                        ". Booking skipped."
                    );
                    continue;
                }

                // Parse booking fields
                LocalDate checkInDate  = LocalDate.parse(f[8], formatter);
                LocalDate checkOutDate = LocalDate.parse(f[9], formatter);

                int roomNumber = Integer.parseInt(f[10]);
                String roomType = f[11];
                double roomPrice = Double.parseDouble(f[12]);

                double paymentAmount = Double.parseDouble(f[13]);
                boolean active = Boolean.parseBoolean(f[14]);
                boolean paid   = Boolean.parseBoolean(f[15]);

                Room room = new Room(roomNumber, roomType, roomPrice);

                Booking booking = new Booking(
                    bookingId,
                    guest,
                    checkInDate,
                    checkOutDate,
                    room,
                    paymentAmount,
                    active,
                    paid
                );

                list.add(booking);
            }
        }

        return list;
    } */
    
    /*public List<Guest> loadGuests(String fileName) throws IOException {

        List<Guest> list = new ArrayList<>();
        File file = new File(fileName);

        if (!file.exists()) return list;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            reader.readLine(); // skip header
            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) continue;

                String[] f = parseCsvLine(line);
                if (f.length < 8) continue;   // ensure password exists or empty

                int guestId = Integer.parseInt(f[0]);
                String name = f[1];
                String contact = f[2];
                String email = f[3];
                String personalID = f[4];
                int loyaltyPoints = Integer.parseInt(f[5]);
                String loyaltyTier = f[6];

                // hashed password stored exactly as saved
                String password = f[7];

                // REBUILD GUEST (constructor must NOT hash again)
                Guest guest = new Guest(
                    guestId,
                    name,
                    contact,
                    email,
                    personalID,
                    loyaltyPoints,
                    loyaltyTier,
                    password   // already hashed — store as-is
                );

                list.add(guest);
            }
        }

        return list;
    } */
    		
    // CSV parser helper
    
    private String[] parseCsvLine(String line) {

        List<String> fields = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean quoted = false;

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);

            if (ch == '"') {
                if (quoted && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    field.append('"');
                    i++;
                } else {
                    quoted = !quoted;
                }
            } else if (ch == ',' && !quoted) {
                fields.add(field.toString());
                field.setLength(0);
            } else {
                field.append(ch);
            }
        }

        fields.add(field.toString());
        return fields.toArray(new String[0]);
    }
}

