package hotel.booking;

import java.util.Scanner;
import hotel.booking.manager.AdminMenu;
import hotel.booking.staff.StaffMenu;
import hotel.booking.guest.GuestManager;
import hotel.booking.manager.StaffManager;

import hotel.booking.guest.GuestMenu;


public class User {
    // Admin access keys
    private static final String STAFF_PASSWORD = "staff123";
    private static final String ADMIN_PASSWORD = "admin123";
    Scanner input = new Scanner(System.in);
    private GuestManager guestManager = new GuestManager();
    private StaffManager staffManager = new StaffManager();

    private BookingCSV storage = new BookingCSV();
    private BookingManager adminBooking = new BookingManager(storage, input);
   

    
    public void start() {
        //   Scanner input = new Scanner(System.in);
        System.out.println("\n---HOTEL BOOKING PLATFORM---");
        System.out.println("Please select user type (1, 2 or 3: ");
        System.out.println("1. Guest");
        System.out.println("2. Staff");
        System.out.println("3. Admin");
        System.out.println("Enter option:");

        String role = input.nextLine().trim().toLowerCase();

        switch (role) {
            case "1":
            System.out.println("Access granted.");
            GuestMenu guestMenu = new GuestMenu(adminBooking, guestManager, staffManager, storage, input);
            guestMenu.start();
            return;
        
       

            case "2":
                while (true) {
                    System.out.print("Enter staff password: ");
                    String entered = input.nextLine().trim();

                    if (entered.equals(STAFF_PASSWORD)) {
                        System.out.println("Login successful.");
                        StaffMenu staffMenu = new StaffMenu(adminBooking, guestManager, staffManager, storage, input);
                        staffMenu.start();
                        return;
                    }

                    System.out.println("Incorrect password.");
                    System.out.print("Try again or press enter to exit: ");
                    entered = input.nextLine().trim();

                    if (entered.isEmpty()) {
                        System.out.println("Login cancelled.");
                        return;
                    }
                }
                
            case "3":
                while (true) {
                    System.out.print("Enter admin password: ");
                    String entered = input.nextLine().trim();

                    if (entered.equals(ADMIN_PASSWORD)) {
                        System.out.println("Admin access granted.");
                        AdminMenu adminMenu = new AdminMenu(adminBooking, guestManager, staffManager, storage, input);
                        adminMenu.start();
                        return;
                    }

                    System.out.println("Incorrect password.");
                    System.out.print("Try again or press enter to exit: ");
                    entered = input.nextLine().trim();

                    if (entered.isEmpty()) {
                        System.out.println("Login cancelled.");
                        return;
                    }
             
                break;  
      
                }
            default:
                System.out.println("Invalid role. Please restart the program.");
        }

      
        input.close();
    } 
    
  
}