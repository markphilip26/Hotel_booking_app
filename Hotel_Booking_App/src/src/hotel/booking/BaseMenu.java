package hotel.booking;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import hotel.booking.guest.Guest;
import hotel.booking.guest.GuestManager;
import hotel.booking.staff.Room;
import hotel.booking.manager.StaffManager;
import hotel.booking.manager.Staff;

public abstract class BaseMenu {

    protected BookingManager adminBooking;
    protected GuestManager guestManager;
    protected StaffManager staffManager;
    protected BookingCSV storage;
    protected Scanner input;

    protected DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public BaseMenu(BookingManager adminBooking, GuestManager guestManager, StaffManager staffManager, BookingCSV storage, Scanner input) {
        this.adminBooking = adminBooking;
        this.guestManager = guestManager;
        this.staffManager = staffManager;
        this.storage = storage;
        this.input = input;
    }

    public abstract void displayMenu();

    public void start() {
        boolean running = true;

        while (running) {
            displayMenu();
            String choice = input.nextLine();

            switch (choice) {
                case "1":
                    searchRoomAvailabilityMenu();
                    pause();
                    break;

                case "2":
                    System.out.print("Enter booking ID: ");
                    int bookingId = input.nextInt();
                    input.nextLine();
                    adminBooking.checkIn(bookingId);
                    pause();
                    break;

                case "3":
                    System.out.print("Enter booking ID: ");
                    bookingId = input.nextInt();
                   input.nextLine();
                    adminBooking.checkOut(bookingId);
                    pause();
                    break;

                case "4":
                    displayBookingsByDate();
                    pause();
                    break;

                case "5":
                    displayBookingById();
                    input.nextLine(); 
                    pause();
                    break; 
                    
                case "6":
                    addGuestMenu();
                    pause();
                    break;

                case "7":
                	DisplayAvailableRoomsByDate();
                    pause();
                    break;

                case "8":
                    addStaffMenu();
                    pause();
                    break; 
                    
                case "9":
                    saveData();
                    break;

                case "0":
                    saveData();
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        System.out.println("Goodbye.");
    }
  
    // Method to display booking by ID and full name for guests
    protected void displayBookingByIdForGuest() {
        System.out.print("Enter your full name: ");
        String fullName = input.nextLine().trim();

        System.out.print("Enter your booking ID: ");
        String idText = input.nextLine().trim();

        int bookingId;
        try {
            bookingId = Integer.parseInt(idText);
        } catch (NumberFormatException e) {
            System.out.println("Invalid booking ID.");
            return;
        }

        Booking booking = adminBooking.findBooking(bookingId);

        if (booking == null) {
            System.out.println("No booking found with ID: " + bookingId);
            return;
        }

        // Compare names (case-insensitive)
        String bookingGuestName = booking.getGuest().getName().trim();

        if (!bookingGuestName.equalsIgnoreCase(fullName)) {
            System.out.println("Name does not match this booking. Access denied.");
            return;
        }

        // Display booking
        System.out.println("\n--- YOUR BOOKING DETAILS ---");
        System.out.println("Booking ID: " + booking.getBookingId());
        System.out.println("Guest: " + bookingGuestName);
        System.out.println("Room: " + booking.getRoom().getRoomNumber());
        System.out.println("Check-in: " + booking.getCheckInDate());
        System.out.println("Check-out: " + booking.getCheckOutDate());
        System.out.println("Payment amount: " + booking.getPaymentAmount());
        System.out.println("Active: " + booking.isActive());
        System.out.println("Paid: " + booking.isPaid());
    }
    // Method to display booking by booking ID
    protected void displayBookingById() {
        System.out.print("Enter booking ID: ");
      //  input.nextLine();
        String inputId = input.nextLine().trim();

        int bookingId;
        try {
            bookingId = Integer.parseInt(inputId);
        } catch (NumberFormatException e) {
            System.out.println("Invalid booking ID.");
            return;
        }

        Booking booking = adminBooking.findBooking(bookingId);

        if (booking == null) {
            System.out.println("No booking found with ID: " + bookingId);
            return;
        }

        System.out.println("\n--- BOOKING DETAILS ---");
        System.out.println("Booking ID: " + booking.getBookingId());
        System.out.println("Guest: " + booking.getGuest().getName());
        System.out.println("Room: " + booking.getRoom().getRoomNumber());
        System.out.println("Check-in: " + booking.getCheckInDate());
        System.out.println("Check-out: " + booking.getCheckOutDate());
        System.out.println("Payment amount: " + booking.getPaymentAmount());

        System.out.println("Active: " + booking.isActive());
        System.out.println("Paid: " + booking.isPaid());
    }
    
    // Method to display rooms without booking:
    protected void DisplayAvailableRoomsByDate() {
    if (input.hasNextLine()) input.nextLine();

    System.out.print("Enter check-in date (dd-MM-yyyy): ");
    String checkInStr = input.nextLine().trim();

    System.out.print("Enter check-out date (dd-MM-yyyy): ");
    String checkOutStr = input.nextLine().trim();

    LocalDate checkIn;
    LocalDate checkOut;

    try {
        checkIn = LocalDate.parse(checkInStr, formatter);
        checkOut = LocalDate.parse(checkOutStr, formatter);
    } catch (Exception e) {
        System.out.println("Invalid date format. Please use dd-MM-yyyy.");
        return;
    }

    //  Method to print rooms
    adminBooking.displayAvailableRoomsByDate(checkIn, checkOut);
    }
    
    // Room search
    public void searchRoomAvailabilityMenu() { 
        System.out.println("\n--- Search Room Availability ---");
        System.out.println("1. Search ALL available rooms");
        System.out.println("2. Search available rooms BY TYPE");
        System.out.print("Enter choice: ");

        String choice = input.nextLine();

        switch (choice) {
            case "1":
                searchAllRoomsByDate();
                break;

            case "2":
                searchRoomsByType();
                break;

            default:
                System.out.println("Invalid option.");
        }
    }

   
    
    protected void searchAllRoomsByDate() {

        if (input.hasNextLine()) input.nextLine();

        System.out.print("Enter check-in date (dd-MM-yyyy): ");
        String checkInStr = input.nextLine().trim();

        System.out.print("Enter check-out date (dd-MM-yyyy): ");
        String checkOutStr = input.nextLine().trim();

        LocalDate checkIn;
        LocalDate checkOut;

        try {
            checkIn = LocalDate.parse(checkInStr, formatter);
            checkOut = LocalDate.parse(checkOutStr, formatter);
        } catch (Exception e) {
            System.out.println("Invalid date format. Please use dd-MM-yyyy.");
            return;
        }

        //  Method to print rooms
        adminBooking.displayAvailableRoomsByDate(checkIn, checkOut);

        // Retrieve the same list again for selection
        List<Room> availableRooms = adminBooking.getAvailableRoomsByDate(checkIn, checkOut);

        if (availableRooms.isEmpty()) {
            return;
        }

        System.out.println("\nEnter the room number to book, or 0 to cancel:");
        int roomNumber = input.nextInt();
        input.nextLine();

        if (roomNumber == 0) {
            System.out.println("Booking cancelled.");
            return;
        }

        Room chosenRoom = null;
        for (Room r : availableRooms) {
            if (r.getRoomNumber() == roomNumber) {
                chosenRoom = r;
                break;
            }
        }
        if (chosenRoom == null) {
            System.out.println("Invalid room number.");
            return;
        }
        
     // Step 4: Create guest
        System.out.println("\nPlease enter guest details:");
        Guest guest = addGuestMenu(); 
        

        Booking booking = adminBooking.newBooking(guest, chosenRoom, checkIn, checkOut);

        System.out.println("Booking created. Proceed to payment? (y/n)");
        String answer = input.nextLine().trim();

        if (!answer.equalsIgnoreCase("y")) {
            System.out.println("Booking cancelled before payment.");
            input.nextLine();
            return;
        }

        boolean paid = adminBooking.confirmPayment();

        if (paid) {
            adminBooking.addBooking(booking);
            System.out.println("Payment successful. Booking confirmed.\nYour booking reference is: " + booking.getBookingId());
        } else {
            System.out.println("Payment failed. Booking not saved.");
            input.nextLine();
        }
    }
    
    protected void searchRoomsByType() {

        // Clear leftover newline if nextInt() was used earlier
        if (input.hasNextLine()) input.nextLine();

        System.out.print("Enter check-in date (dd-MM-yyyy): ");
        String checkInStr = input.nextLine().trim();

        System.out.print("Enter check-out date (dd-MM-yyyy): ");
        String checkOutStr = input.nextLine().trim();

        LocalDate checkIn;
        LocalDate checkOut;

        try {
            checkIn = LocalDate.parse(checkInStr, formatter);
            checkOut = LocalDate.parse(checkOutStr, formatter);
        } catch (Exception e) {
            System.out.println("Invalid date format. Please use dd-MM-yyyy.");
            return;
        }

        System.out.print("Enter room type: ");
        String roomType = input.nextLine().trim();

        // Display rooms of that type
        adminBooking.displayAvailableRoomsByType(checkIn, checkOut, roomType);

        // Retrieve list for selection
        List<Room> availableRooms = adminBooking.getAvailableRoomsByType(checkIn, checkOut, roomType);

        if (availableRooms.isEmpty()) {
            System.out.println("No rooms of this type available for the selected dates.");
            return;
        }

        System.out.println("\nEnter the room number to book, or 0 to cancel:");
        int roomNumber = input.nextInt();
        input.nextLine(); // clear newline

        if (roomNumber == 0) {
            System.out.println("Booking cancelled.");
            return;
        }

        Room chosenRoom = null;
        for (Room r : availableRooms) {
            if (r.getRoomNumber() == roomNumber) {
                chosenRoom = r;
                break;
            }
        }

        if (chosenRoom == null) {
            System.out.println("Invalid room number.");
            return;
        }

        // Step 4: Create guest
        System.out.println("\nPlease enter guest details:");
        Guest guest = addGuestMenu();

        // Step 5: Create booking object (not saved yet)
        Booking booking = adminBooking.newBooking(guest, chosenRoom, checkIn, checkOut);

        System.out.println("Booking created. Proceed to payment? (y/n)");
        String answer = input.nextLine().trim();

        if (!answer.equalsIgnoreCase("y")) {
            System.out.println("Booking cancelled before payment.");
            input.nextLine();
            return;
        }

        // Step 6: Payment
        boolean paid = adminBooking.confirmPayment();

        if (paid) {
            booking.setPaid(true);
            booking.setActive();
            adminBooking.addBooking(booking);
            System.out.println("Payment successful. Booking confirmed.\nYour booking reference is: " + booking.getBookingId());
        } else {
            System.out.println("Payment failed. Booking not saved.");
            input.nextLine();
            return;
        }
    } 
    
    
    
 /*   protected void searchRoomsByType() {

        // Clear leftover newline if nextInt() was used earlier
        if (input.hasNextLine()) input.nextLine();

        System.out.print("Enter check-in date (dd-MM-yyyy): ");
        String checkInStr = input.nextLine().trim();

        System.out.print("Enter check-out date (dd-MM-yyyy): ");
        String checkOutStr = input.nextLine().trim();

        LocalDate checkIn;
        LocalDate checkOut;

        try {
            checkIn = LocalDate.parse(checkInStr, formatter);
            checkOut = LocalDate.parse(checkOutStr, formatter);
        } catch (Exception e) {
            System.out.println("Invalid date format. Please use dd-MM-yyyy.");
            return;
        }

        System.out.print("Enter room type: ");
        String roomType = input.nextLine().trim();

        adminBooking.displayAvailableRoomsByType(checkIn, checkOut, roomType);
    } */

    protected void pause() {
        System.out.println("\nPress ENTER to return to the menu...");
        input.nextLine();
    }

    protected void displayBookingsByDate() {

        // Clear leftover newline if nextInt() was used earlier
        if (input.hasNextLine()) input.nextLine();

        System.out.print("Enter check-in date (dd-MM-yyyy): ");
        String dateInput = input.nextLine().trim();

        try {
            LocalDate date = LocalDate.parse(dateInput, formatter);
            adminBooking.displayBookingsOnDate(date);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use dd-MM-yyyy.");
        }
    }

    protected Guest addGuestMenu() {
        System.out.print("Enter name: ");
        String name = input.nextLine();

        System.out.print("Enter contact number: ");
        String contactNumber = input.nextLine();

        System.out.print("Enter email: ");
        String email = input.nextLine();

        System.out.print("Enter personal ID: ");
        String personalID = input.nextLine();

        System.out.print("Enter password (optional): ");
        String password = input.nextLine();
        if (password.trim().isEmpty()) {
            password = null;
        }

        Guest newGuest = guestManager.addGuest(name, contactNumber, email, personalID, password);

        if (newGuest != null) {
            System.out.println("Guest created successfully!");
            System.out.println("Assigned Guest ID: " + newGuest.getGuestId());
        } else {
            System.out.println("Guest creation failed.");
        }
        return newGuest;
    }

    protected void saveData() {
        try {
            storage.saveRooms(Arrays.asList(adminBooking.getRooms()), "rooms.csv");
            storage.saveBookings(adminBooking.getBookings(), "bookings.csv");
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.out.println("Could not save data:" + e.getMessage());
        }
    }
    
    // Add staff profile
    protected Staff addStaffMenu() {
        System.out.print("Enter name: ");
        String name = input.nextLine();

        System.out.print("Enter contact number: ");
        String contactNumber = input.nextLine();

        System.out.print("Enter email: ");
        String email = input.nextLine();

        System.out.print("Enter password ");
        String password = input.nextLine();
        if (password.trim().isEmpty()) {
            password = null;
        }

        Staff newStaff = staffManager.addStaff(name, contactNumber, email, password);

        if (newStaff != null) {
            System.out.println("Staff profile created successfully!");
            System.out.println("Assigned Staff ID: " + newStaff.getStaffId());
        } else {
            System.out.println("New staff profile failed.");
        }
        return newStaff;
    }


    
    // hashpassword method
    protected String hashPassword(String password) {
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
    
    
    
    public Guest guestLogin() {
        System.out.print("Email: ");
        String email = input.nextLine().trim();

        System.out.print("Password: ");
        String password = input.nextLine();

        String hashedInput = hashPassword(password);

        Guest guest = guestManager.findGuestByEmail(email);

        if (guest == null) {
            System.out.println("No guest found with that email.");
            return null;
        }

        if (!guest.getPassword().equals(hashedInput)) {
            System.out.println("Incorrect password.");
            return null;
        }

        System.out.println("Login successful.");
        return guest;
    }
    
}