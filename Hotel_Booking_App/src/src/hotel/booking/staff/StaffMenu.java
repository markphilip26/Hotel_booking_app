package hotel.booking.staff;

import java.util.Scanner;
import hotel.booking.BookingCSV;
import hotel.booking.BookingManager;
import hotel.booking.guest.GuestManager;
import hotel.booking.BaseMenu;
import hotel.booking.manager.StaffManager;


public class StaffMenu extends BaseMenu {

    public StaffMenu(BookingManager adminBooking, GuestManager guestManager, StaffManager staffManager, BookingCSV storage, Scanner input){
        super(adminBooking, guestManager, staffManager, storage, input);
    }

    @Override
    public void displayMenu() {
        System.out.println("\n---STAFF MENU---");
        System.out.println("1. Check room availability by date");
        System.out.println("2. Check in a guest");
        System.out.println("3. Check out a guest");
        System.out.println("4. Display bookings by date");
        System.out.println("5. Display booking by booking ID"); 
        System.out.println("6. Create a guest record");
        System.out.println("7. Display rooms by date");
        System.out.println("8. Create a staff profile");
        System.out.println("9. Save data");
        System.out.println("0. Exit");
        System.out.print("Enter choice:");
    }
}
