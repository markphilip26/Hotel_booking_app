package hotel.booking.guest;


import java.util.Scanner;
// import hotel.booking.guest.BookingLoyal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
//import java.time.format.DateTimeParseException;
import java.util.List;

import hotel.booking.BaseMenu;
import hotel.booking.Booking;
import hotel.booking.BookingCSV;
import hotel.booking.BookingManager;
import hotel.booking.staff.Room;
import hotel.booking.manager.StaffManager;



public class GuestMenu extends BaseMenu {

    public GuestMenu(BookingManager adminBooking, GuestManager guestManager, StaffManager staffManager, BookingCSV storage, Scanner input){
        super(adminBooking, guestManager, staffManager, storage, input);
    }

    @Override
    public void displayMenu() {
        System.out.println("\n---GUEST MENU---");
        System.out.println("1. Check room availability by date");
        System.out.println("2. Display my bookings");
        System.out.println("3. Create guest profile");
        System.out.println("4. Log in to guest profile");
        System.out.println("0. Exit");
        System.out.print("Enter choice:");
    }
    
    protected DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");


    @Override
    public void start() {
    //	System.out.println("DEBUG: first char in buffer = '" + input.nextLine() + "'");

        boolean running = true;

        while (running) {
            displayMenu();
            String choice = input.nextLine();

            switch (choice) {
                case "1":
                	searchRoomsByTypeForGuest();
                    pause();
                    break;

                case "2":
                	displayBookingByIdForGuest();   
                    pause();
                    break;

                case "3":
                	addGuestMenu();
                    pause();
                    break;
                    
                case "4":
                	 Guest guest = guestLogin();
                	    if (guest != null) {
                	        guestDashboard(guest);   
                	    }
                	    break;
                    
                    
                    

                case "0":
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        System.out.println("Goodbye.");
    }
    
    
    protected void searchRoomsByTypeForGuest() {

      //  if (input.hasNextLine()) input.nextLine();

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

        // Get available rooms of that type
        List<Room> availableRooms = adminBooking.getAvailableRoomsByType(checkIn, checkOut, roomType);

        if (availableRooms.isEmpty()) {
            System.out.println("Sorry, no rooms of this type are available for the selected dates.");
            return;
        }

        // Guest should NOT see the list — only a confirmation
        System.out.println("Good news! A room of this type is available.");
        System.out.println("Would you like to book it? (y/n)");

        String answer = input.nextLine().trim();

        if (!answer.equalsIgnoreCase("y")) {
            System.out.println("Booking cancelled.");
            return;
        }

        // Pick the first available room silently
        Room chosenRoom = availableRooms.get(0);

        // Guest details
        System.out.println("\nPlease enter guest details:");
        Guest guest = addGuestMenu();

        // Create booking object (not saved yet)
        Booking booking = adminBooking.newBooking(guest, chosenRoom, checkIn, checkOut);

        System.out.println("Booking created. Proceed to payment? (y/n)");
        String payAnswer = input.nextLine().trim();

        if (!payAnswer.equalsIgnoreCase("y")) {
            System.out.println("Booking cancelled before payment.");
            return;
        }

        boolean paid = adminBooking.confirmPayment();

        if (paid) {
            booking.setPaid(true);
            booking.setActive();
            adminBooking.addBooking(booking);
            System.out.println("Payment successful. Booking confirmed.\nYour booking reference is: " + booking.getBookingId());
        } else {
            System.out.println("Payment failed. Booking not saved.");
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
  
    
    private void guestDashboard(Guest guest) {
        while (true) {
            System.out.println("\n--- Guest Options ---");
            System.out.println("1. View Profile");
            System.out.println("2. Edit Profile");
            System.out.println("3. Delete Account");
            System.out.println("3. Update Password");

            System.out.println("0. Logout");

            System.out.print("Choose an option: ");
            String choice = input.nextLine();

            switch (choice) {
                case "1":
                    viewProfile(guest);
                    break;

                case "2":
                    editProfile(guest);
                    break;

                case "3":
                    deleteAccount(guest);
                    return; // exit after deletion
                    
                case "4":
                    updatePassword(guest);
                    return; 

                case "0":
                    return; // logout

                default:
                    System.out.println("Invalid choice.");
            }
        }
             
    }
    // View profile method
    private void viewProfile(Guest guest) {
        System.out.println("\n--- Your Profile ---");
        System.out.println("Name: " + guest.getName());
        System.out.println("Personal ID: " + guest.getPersonalId());
        System.out.println("Bookings: " + adminBooking.findBookingByGuest(guest));


        System.out.println("Email: " + guest.getEmail());
        System.out.println("Phone: " + guest.getContactNumber());
    }
    
    
    
    
    private void editProfile(Guest guest) {
        System.out.println("\n--- Edit Profile ---");

        System.out.print("New name (leave blank to keep current): ");
        String name = input.nextLine().trim();
        if (!name.isEmpty()) {
            guest.setGuestName(name);
        }

        System.out.print("New phone (leave blank to keep current): ");
        String phone = input.nextLine().trim();
        if (!phone.isEmpty()) {
            guest.setContactNumber(phone);
        }

        // save changes to file
        guestManager.saveGuests();

        System.out.println("Profile updated.");
    }
    // Delete account
    private void deleteAccount(Guest guest) {
        System.out.print("Are you sure you want to delete your account? (y/n): ");
        String confirm = input.nextLine().trim().toLowerCase();

        if (confirm.equals("y")) {
            boolean removed = adminBooking.deleteGuest(guest);
            if (removed) {
                System.out.println("Your account has been deleted.");
            } else {
                System.out.println("Error: account could not be deleted.");
            }
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
    
    
// Update password
    public boolean updatePassword(Guest guest) {

        if (guest == null) {
            return false;
        }

        System.out.print("Enter new password: ");
        String newPassword = input.nextLine().trim();

        if (newPassword.isBlank()) {
            System.out.println("Password cannot be empty.");
            return false;
        }

        String hashed = hashPassword(newPassword);
        guest.setPassword(hashed);

        guestManager.saveGuests();

        System.out.println("Password updated successfully.");
        return true;
    }
    
}
