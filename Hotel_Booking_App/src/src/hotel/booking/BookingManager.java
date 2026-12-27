package hotel.booking;

import java.io.BufferedReader;
import java.time.temporal.ChronoUnit;

import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate; 
import java.time.format.DateTimeFormatter;
// import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.io.File;
import java.util.Map;
//import java.util.HashMap;
import java.util.stream.Collectors;

import hotel.booking.guest.Guest;
import hotel.booking.guest.GuestManager;
import hotel.booking.staff.Room;
import hotel.booking.staff.RoomFactory;

import java.util.Scanner;

public class BookingManager {

    private static final String BOOKINGS_FILE = "bookings.csv";
    private static final String GUESTS_FILE = "guests.csv";

    private BookingCSV storage;
    private final Scanner scanner;
    private boolean paid;

    private List<Guest> guests = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

    private Room[] rooms = new Room[100];
    private int roomCount = 0;

    public BookingManager(BookingCSV storage, Scanner scanner) {
        this.storage = storage;
        this.scanner = scanner;
        this.paid = false;

        loadGuests();
      //  loadRooms();
    

        File file = new File("rooms.csv");
        if (file.exists()) {
            rooms = loadRoomsFromCSV();
            roomCount = rooms.length;
        } else {
            rooms = RoomFactory.generateRooms();
            roomCount = rooms.length;
        }
        
      loadBookings();  
    }
    
    
    
    public void saveBookings() {
        try {
            storage.saveBookings(bookings, BOOKINGS_FILE);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadGuests() {
        try {
            guests = storage.loadGuests(GUESTS_FILE);
        } catch (IOException e) {
            e.printStackTrace();
            guests = new ArrayList<>();
        }
    }

    public Booking newBooking(Guest guest,
                              Room room,
                              LocalDate checkInDate,
                              LocalDate checkOutDate) {

        boolean active = false;
        boolean paid = false;

        double paymentAmount =
                room.getRoomPrice() *
                ChronoUnit.DAYS.between(checkInDate, checkOutDate);

        return new Booking(
                guest,
                checkInDate,
                checkOutDate,
                room,
                paymentAmount,
                active,
                paid
        );
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
        saveBookings();
    }

    public boolean isPaid() { return paid; }

    public Room[] getRooms() { return rooms; }

    public List<Booking> getBookings() { return bookings; }

    public boolean addRoom(Room room) {
        if (room == null || roomCount == rooms.length) return false;
        if (findRoom(room.getRoomNumber()) != null) return false;

        rooms[roomCount] = room;
        roomCount++;
        return true;
    }

    public Room[] loadRoomsFromCSV() {
        List<Room> list = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("rooms.csv"))) {
            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                String[] parts = line.split(",");

                int roomNumber = Integer.parseInt(parts[0].replace("\"", ""));
                String roomType = parts[1].replace("\"", "");
                double roomPrice = Double.parseDouble(parts[2].replace("\"", ""));

                list.add(new Room(roomNumber, roomType, roomPrice));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return list.toArray(new Room[0]);
    }

    public void loadBookings() {
        try {
            Map<Integer, Guest> guestMap = guests.stream()
                    .collect(Collectors.toMap(Guest::getGuestId, g -> g));

            bookings = storage.loadBookings(BOOKINGS_FILE, guestMap);

        } catch (IOException e) {
            e.printStackTrace();
            bookings = new ArrayList<>();
        }
    }

	/*
	 * private Room findRoom(int roomNumber) { for (int i = 0; i < roomCount; i++) {
	 * if (rooms[i].getRoomNumber() == roomNumber) { return rooms[i]; } } return
	 * null; }
	 */















/* public class BookingManager {

    private static final String BOOKINGS_FILE = "bookings.csv";
    private static final String GUESTS_FILE = "guests.csv";
    private BookingCSV storage;
    private final Scanner scanner;     // shared scanner from UserMenu
    private boolean paid;
    private List<Guest> guests = new ArrayList<>();

    private List<Booking> bookings = new ArrayList<>();
    private Room[] rooms = new Room[100];
    private int roomCount = 0;

    public BookingManager(BookingCSV storage, Scanner scanner) {
        this.storage = storage;
        this.scanner = scanner;   
        this.paid = false;
    //  System.out.println("DEBUG: BookingLoyal constructor running!");
        loadBookings();

        
        File file = new File("rooms.csv");

        if (file.exists()) {
            rooms = loadRoomsFromCSV();
            roomCount = rooms.length;
        } else {
            rooms = RoomFactory.generateRooms();
            roomCount = rooms.length;
        }
    }

    public void saveBookings() {
        try {
            storage.saveBookings(bookings, BOOKINGS_FILE);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Possible replace loading methods */
  /*  List<Guest> guests = storage.loadGuests("guests.csv");

 // 2. Build lookup map
 Map<Integer, Guest> guestMap = guests.stream()
     .collect(Collectors.toMap(Guest::getGuestId, g -> g));

 // 3. Load bookings using the guest map
 List<Booking> bookings = storage.loadBookings("bookings.csv", guestMap);
    */
    
/* 999    // load guests
    public void loadGuests() {
        try {
            guests = storage.loadGuests(GUESTS_FILE);

            // FIX: update bookingCounter to highest existing ID
			/*
			 * int maxId = guests.stream() .mapToInt(Guest::getGuestId) .max()
			 * .orElse(1000);
			 */
         //   Booking.setBookingCounter(maxId);

 /*       } catch (IOException e) {
            e.printStackTrace();
            guests = new ArrayList<>();
        }
    }
    
 // 2. Build lookup map
    Map<Integer, Guest> guestMap = guests.stream()
        .collect(Collectors.toMap(Guest::getGuestId, g -> g));

    
   /* public void loadBookings() {
    	
        try {
            bookings = storage.loadBookings(BOOKINGS_FILE);
        } catch (IOException e) {
            e.printStackTrace();
            bookings = new ArrayList<>();
        }
    } */

 /* 999   public Booking newBooking(Guest guest,
            Room room,
            LocalDate checkInDate,
            LocalDate checkOutDate) {

// At creation time, booking is not active and not paid
boolean active = false;
boolean paid = false;

double paymentAmount =
room.getRoomPrice() *
ChronoUnit.DAYS.between(checkInDate, checkOutDate);

return new Booking(		
			    guest,
			    checkInDate,
			    checkOutDate,
			    room,
			    paymentAmount,
			    active,
			    paid
			);
    }  
    
    public void addBooking(Booking booking) {
        bookings.add(booking);
        saveBookings();
    }

    public boolean isPaid() { return paid; }

    public Room[] getRooms() { return rooms; }

    public List<Booking> getBookings() { return bookings; }

    public boolean addRoom(Room room) {
        if (room == null || roomCount == rooms.length) return false;
        if (findRoom(room.getRoomNumber()) != null) return false;

        rooms[roomCount] = room;
        roomCount++;
        return true;
    }

    public Room[] loadRoomsFromCSV() {
        List<Room> list = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("rooms.csv"))) {
            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {

                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                String[] parts = line.split(",");

                int roomNumber = Integer.parseInt(parts[0].replace("\"", ""));
                String roomType = parts[1].replace("\"", "");
                double roomPrice = Double.parseDouble(parts[2].replace("\"", ""));

                list.add(new Room(roomNumber, roomType, roomPrice));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return list.toArray(new Room[0]);
    } 
    
    // new load bookings
    public void loadBookings() {
        try {
            // Build lookup map from loaded guests
            Map<Integer, Guest> guestMap = guests.stream()
                    .collect(Collectors.toMap(Guest::getGuestId, g -> g));

            bookings = storage.loadBookings(BOOKINGS_FILE, guestMap);

        } catch (IOException e) {
            e.printStackTrace();
            bookings = new ArrayList<>();
        }
    } 
 /*   public void loadBookings() {
        try {
            bookings = storage.loadBookings(BOOKINGS_FILE);

            // FIX: update bookingCounter to highest existing ID
       //     int maxId = bookings.stream()
       //             .mapToInt(Booking::getBookingId)
        //            .max()
        //            .orElse(1000);

         //   Booking.setBookingCounter(maxId);

        } catch (IOException e) {
            e.printStackTrace();
            bookings = new ArrayList<>();
        }
    }
    */

    // Method to delete guest profile
    public boolean deleteGuest(Guest guest) {
        return guests.remove(guest);  
    }
    
    public List<Room> getVacantRooms(LocalDate date) {
        List<Room> vacant = new ArrayList<>();

        for (int i = 0; i < roomCount; i++) {
            Room room = rooms[i];
            boolean booked = false;

            for (Booking b : bookings) {
                if (b.getRoom().getRoomNumber() == room.getRoomNumber()) {
                    if (!date.isBefore(b.getCheckInDate()) &&
                        !date.isAfter(b.getCheckOutDate())) {
                        booked = true;
                        break;
                    }
                }
            }

            if (!booked) vacant.add(room);
        }

        return vacant;
    }

    public List<Room> getBookedRooms(LocalDate date) {
        List<Room> bookedRooms = new ArrayList<>();

        for (Booking b : bookings) {
            if (!date.isBefore(b.getCheckInDate()) &&
                !date.isAfter(b.getCheckOutDate())) {

                bookedRooms.add(b.getRoom());
            }
        }

        return bookedRooms;
    }

    public List<Booking> getBookingsOnDate(LocalDate date) {
        List<Booking> list = new ArrayList<>();

        for (Booking b : bookings) {
            if (!date.isBefore(b.getCheckInDate()) &&
                !date.isAfter(b.getCheckOutDate())) {

                list.add(b);
            }
        }

        return list;
    }

    public void displayVacantRooms(LocalDate date) {
        List<Room> vacant = getVacantRooms(date);

        if (vacant.isEmpty()) {
            System.out.println("No vacant rooms on " + date);
            return;
        }

        System.out.println("Vacant rooms on " + date + ":");
        for (Room r : vacant) {
            System.out.println(
                "Room " + r.getRoomNumber() +
                " (" + r.getRoomType() + ")" +
                " - Price: " + r.getRoomPrice()
            );
        }
    }

    public void displayBookedRooms(LocalDate date) {
        List<Room> booked = getBookedRooms(date);

        if (booked.isEmpty()) {
            System.out.println("No booked rooms on " + date);
            return;
        }

        System.out.println("Booked rooms on " + date + ":");
        for (Room r : booked) {
            System.out.println(
                "Room " + r.getRoomNumber() +
                " (" + r.getRoomType() + ")" +
                " - Price: " + r.getRoomPrice()
            );
        }
    }

    public void displayAllRooms() {
        System.out.println("\n--- ALL ROOMS ---");
        if (roomCount == 0) {
            System.out.println("No rooms added yet.");
            return;
        }

        for (int i = 0; i < roomCount; i++) {
            Room r = rooms[i];
            System.out.println(
                "Room " + r.getRoomNumber() +
                " (" + r.getRoomType() + ")" +
                " - Price: " + r.getRoomPrice()
            );
        }
    }

    public void displayBookingsOnDate(LocalDate date) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        List<Booking> list = getBookingsOnDate(date);

        if (list.isEmpty()) {
            System.out.println("No bookings on " + date.format(formatter));
            return;
        }

        System.out.println("Bookings on " + date + ":");
        for (Booking b : list) {
            System.out.println("Booking " + b.getBookingId() +
                    " - Guest: " + b.getGuest().getName() +
                    ", Room: " + b.getRoom().getRoomNumber());
        }
    }

    public Room findRoom(int roomNumber) {
        for (int i = 0; i < roomCount; i++) {
            if (rooms[i].getRoomNumber() == roomNumber) return rooms[i];
        }
        return null;
    }

    public Booking findBooking(int bookingId) {
        return bookings.stream()
                .filter(b -> b.getBookingId() == bookingId)
                .findFirst()
                .orElse(null);
    }
    
    
    public Booking findBookingByGuest(Guest guest) {
        return bookings.stream()
                .filter(b -> b.getGuest() == guest)
                .findFirst()
                .orElse(null);
    }

    // Define a method to search available rooms by date, allowing an overlap
    public List<Room> getAvailableRoomsByDate(LocalDate checkInDate, LocalDate checkOutDate) {
        List<Room> vacant = new ArrayList<>();

        for (int i = 0; i < roomCount; i++) {
            Room room = rooms[i];
            boolean booked = false;

            for (Booking b : bookings) {

                
                boolean overlaps =
                    b.getCheckOutDate().isAfter(checkInDate) &&
                    b.getCheckInDate().isBefore(checkOutDate);

                if (b.getRoom().getRoomNumber() == room.getRoomNumber() && overlaps) {
                    booked = true;
                    break;
                }
            }

            if (!booked) {
                vacant.add(room);
            }
        }

        return vacant;
    }
 

    // Use this method that allows a filter by room type:
    public List<Room> getAvailableRoomsByType(LocalDate checkInDate,
                                                  LocalDate checkOutDate,
                                                  String roomType) {

        List<Room> allVacant = getAvailableRoomsByDate(checkInDate, checkOutDate);
        List<Room> filtered = new ArrayList<>();

        for (Room r : allVacant) {
            if (r.getRoomType().equalsIgnoreCase(roomType)) {
                filtered.add(r);
            }
        }
        return filtered;   // ← REQUIRED
    }
    
    
    // Now methods to display these rooms:
    public void displayAvailableRoomsByDate(LocalDate checkInDate,
            LocalDate checkOutDate) {

List<Room> rooms = getAvailableRoomsByDate(checkInDate, checkOutDate);

if (rooms.isEmpty()) {
System.out.println("No rooms available between " + checkInDate + " and " + checkOutDate);
return;
}

System.out.println("Available rooms between " + checkInDate + " and " + checkOutDate + ":");

for (Room r : rooms) {
System.out.println("Room " + r.getRoomNumber() +
" (" + r.getRoomType() + ")" +
" - Price: " + r.getRoomPrice());
}
}

    // Display by room type
public void displayAvailableRoomsByType(LocalDate checkInDate,
            LocalDate checkOutDate,
            String roomType) {

List<Room> rooms = getAvailableRoomsByType(checkInDate, checkOutDate, roomType);

if (rooms.isEmpty()) {
System.out.println("No " + roomType + " rooms available between " +
checkInDate + " and " + checkOutDate);
return;
}

System.out.println("Available " + roomType + " rooms between " +
checkInDate + " and " + checkOutDate + ":");

for (Room r : rooms) {
System.out.println("Room " + r.getRoomNumber() +
" (" + r.getRoomType() + ")" +
" - Price: " + r.getRoomPrice());
}
}
    
    public void checkIn(int bookingId) {
        Booking booking = findBooking(bookingId);

        if (booking == null) {
            System.out.println("Booking not found.");
            return;
        }

        LocalDate today = LocalDate.now();

        if (!today.isBefore(booking.getCheckInDate()) &&
            !today.isAfter(booking.getCheckOutDate())) {

            booking.setActive();
            saveBookings();

            System.out.println("Guest " + booking.getGuest().getName() +
                    " has checked in to room " + booking.getRoom().getRoomNumber());
        } else {
            System.out.println("Cannot check in: current date is outside booking period.");
        }
    }

    public void checkOut(int bookingId) {
        Booking booking = findBooking(bookingId);

        if (booking == null) {
            System.out.println("Booking not found.");
            return;
        }

        LocalDate today = LocalDate.now();

        if (!today.isBefore(booking.getCheckInDate()) &&
            !today.isAfter(booking.getCheckOutDate())) {

            booking.setInactive();
            saveBookings();

            System.out.println("Guest " + booking.getGuest().getName() +
                    " has checked out of room " + booking.getRoom().getRoomNumber());
        } else {
            System.out.println("Cannot check out: current date is outside booking period.");
        }
    }

    public void markBookingAsPaid(int bookingId) {
        for (Booking b : bookings) {
            if (b.getBookingId() == bookingId) {
                b.markAsPaid();
                saveBookings();
                return;
            }
        }
        System.out.println("Booking ID " + bookingId + " not found.");
    }

 /*   public Booking createBooking(Guest guest,
                              int roomNumber,
                              LocalDate checkInDate,
                              LocalDate checkOutDate) {

        Room room = findRoom(roomNumber);

        if (room == null) {
            System.out.println("Room not found.");
            return null;
        }

        boolean paid = confirmPayment();
        boolean active = false;

        Booking booking = new Booking(
            guest,
            checkInDate,
            checkOutDate,
            room,
            active,
            paid
        ); 

        addBooking(booking);

        System.out.println("Booking created with ID: " + booking.getBookingId());
        return booking;
    } */
    public Booking createBooking(Guest guest,
            int roomNumber,
            LocalDate checkInDate,
            LocalDate checkOutDate) {

Room room = findRoom(roomNumber);

if (room == null) {
System.out.println("Room not found.");
return null;
}

boolean paid = confirmPayment();
boolean active = false;

double paymentAmount =
room.getRoomPrice() *
ChronoUnit.DAYS.between(checkInDate, checkOutDate);

Booking booking = new Booking(
guest,
checkInDate,
checkOutDate,
room,
paymentAmount,
active,
paid
);

addBooking(booking);

System.out.println("Booking created with ID: " + booking.getBookingId());
return booking;
}

    public boolean confirmPayment() {
        int attempts = 0;

        while (attempts < 3) {
            System.out.print("Has this booking been paid? (yes/no): ");
            String input = scanner.nextLine().trim().toLowerCase();

            if (input.equals("yes")) {
                return true;
            }
            if (input.equals("no")) {
                return false;
            }

            attempts++;
            System.out.println("Invalid input. Please type 'yes' or 'no'. (" 
                               + (3 - attempts) + " attempts remaining)");
        }

        System.out.println("Too many invalid attempts. Payment confirmation failed.");
        return false;
    }

    public void awardPoints(int bookingId, GuestManager guestManager) {
        Booking booking = findBooking(bookingId);

        if (booking == null) {
            System.out.println("Booking not found.");
            return;
        }

        if (!booking.isPaid()) {
            System.out.println("Cannot award points: booking not paid.");
            return;
        }

        guestManager.awardLoyaltyPoints(booking);
    }

    public void displayAllBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Booking b : bookings) {
            System.out.println(
                "Booking ID: " + b.getBookingId() +
                ", Guest: " + b.getGuest().getName() +
                ", Room: " + b.getRoom().getRoomNumber() +
                ", Check-in: " + b.getCheckInDate() +
                ", Check-out: " + b.getCheckOutDate() +
                ", Active: " + b.isActive() +
                ", Paid: " + b.isPaid() +
                ", Payment Amount: " + b.getPaymentAmount()
            );
        }
    }
        
        // Add higher level manger functions:
  
    
    // AMEND 2
    public boolean amendRoom(int roomNumber, String newType, double newPrice) {

        for (int i = 0; i < rooms.length; i++) {
            Room r = rooms[i];

            if (r != null && r.getRoomNumber() == roomNumber) {

                r.setRoomType(newType);
                r.setRoomPrice(newPrice);

                try {
                    storage.saveRooms(Arrays.asList(rooms), "rooms.csv");
                } catch (IOException e) {
                    e.printStackTrace();
                }

                System.out.println("Room " + roomNumber + " updated.");
                return true;
            }
        }

        System.out.println("Room " + roomNumber + " not found.");
        return false;
    }
    
    // Remove room
    public boolean removeRoom(int roomNumber) {

        for (int i = 0; i < rooms.length; i++) {
            Room r = rooms[i];

            if (r != null && r.getRoomNumber() == roomNumber) {

                // Mark the room as deleted
                rooms[i] = null;

                // Save the updated array
                try {
                    storage.saveRooms(Arrays.asList(rooms), "rooms.csv");
                } catch (IOException e) {
                    e.printStackTrace();
                }

                System.out.println("Room " + roomNumber + " removed (nullified).");
                return true;
            }
        }

        System.out.println("Room " + roomNumber + " not found.");
        return false;
    }

    // Amend or cancel a booking
   /* public boolean cancelBooking(int bookingId) {

        for (Booking b : bookings) {
            if (b.getBookingId() == bookingId) {
                bookings.remove(b);
                saveBookings();   // 
                return true;
            }
        }
        return false;
    }
    */
    public boolean cancelBooking(int bookingId) {

        for (Booking b : bookings) {
            if (b.getBookingId() == bookingId) {
                bookings.remove(b);
                saveBookings();
                System.out.println("Booking " + bookingId + " was successfully cancelled.");
                return true;
            }
        }
// Testing
        System.out.println("Cancellation failed: Booking " + bookingId + " not found.");
        return false;
    }
    
    // Amend a booking
  /*  public boolean amendBooking(int bookingId, Booking updatedValues) {

        for (Booking b : bookings) {
            if (b.getBookingId() == bookingId) {

                if (updatedValues.getGuest().getGuestId() != 0)
                    b.getGuest().setGuestId(updatedValues.getGuest().getGuestId());

                if (updatedValues.getGuest().getName() != null)
                    b.getGuest().setGuestName(updatedValues.getGuest().getName());

                if (updatedValues.getGuest().getContactNumber() != null)
                    b.getGuest().setContactNumber(updatedValues.getGuest().getContactNumber());

                if (updatedValues.getGuest().getEmail() != null)
                    b.getGuest().setEmail(updatedValues.getGuest().getEmail());

                if (updatedValues.getGuest().getPersonalId() != null)
                    b.getGuest().setPersonalId(updatedValues.getGuest().getPersonalId());

                if (updatedValues.getGuest().getLoyaltyPoints() != 0)
                    b.getGuest().setLoyaltyPoints(updatedValues.getGuest().getLoyaltyPoints());

                if (updatedValues.getGuest().getLoyaltyTier() != null)
                    b.getGuest().setLoyaltyTier(updatedValues.getGuest().getLoyaltyTier());

                if (updatedValues.getCheckInDate() != null)
                    b.setCheckInDate(updatedValues.getCheckInDate());

                if (updatedValues.getCheckOutDate() != null)
                    b.setCheckOutDate(updatedValues.getCheckOutDate());

                if (updatedValues.getRoom().getRoomNumber() != 0)
                    b.getRoom().setRoomNumber(updatedValues.getRoom().getRoomNumber());

                if (updatedValues.getRoom().getRoomType() != null)
                    b.getRoom().setRoomType(updatedValues.getRoom().getRoomType());

                if (updatedValues.getRoom().getRoomPrice() != 0)
                	b.getRoom().setRoomPrice(updatedValues.getRoom().getRoomPrice());

                if (updatedValues.getPaymentAmount() != 0)
                    b.setPaymentAmount(updatedValues.getPaymentAmount());

                // booleans: only update if explicitly set
                b.setAsActive(updatedValues.isActive());
                b.setPaid(updatedValues.isPaid());

                saveBookings();
                return true;
            }
        }
        return false;
    }
    
    
    */
    
    
}