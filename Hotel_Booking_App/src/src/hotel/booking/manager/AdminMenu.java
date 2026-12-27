package hotel.booking.manager;

import java.util.Scanner;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;

import hotel.booking.BookingCSV;
import hotel.booking.BookingManager;
import hotel.booking.guest.Guest;
import hotel.booking.guest.GuestManager;
import hotel.booking.staff.Room;
import hotel.booking.BaseMenu;
import hotel.booking.Booking;
import hotel.booking.manager.StaffManager;


public class AdminMenu extends BaseMenu {

    private ReportManager reportManager;

    public AdminMenu(BookingManager adminBooking,
                     GuestManager guestManager,
                     StaffManager staffManager,
                     BookingCSV storage,
                     Scanner input) {

        super(adminBooking, guestManager, staffManager, storage, input);

        // Create ReportManager using the booking list from adminBooking
        this.reportManager = new ReportManager(adminBooking.getBookings());
    }
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");


    @Override
    public void displayMenu() {

        boolean running = true;

        while (running) {

            System.out.println("\n---ADMIN MENU---");
            System.out.println("1. Check room availability by date");
            System.out.println("2. Check in a guest");
            System.out.println("3. Check out a guest");
            System.out.println("4. Display bookings by date");
            System.out.println("5. Display bookings by booking ID"); 
            System.out.println("6. Create a guest record");
            System.out.println("7. Display rooms by date");
            System.out.println("8. Amend or remove rooms");
            System.out.println("9. Generate Reports");
            System.out.println("10. Cancel a booking");
            System.out.println("11. Amend a booking");


            System.out.println("12. Save data");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            int choice = input.nextInt();
            input.nextLine();
            
            switch (choice) {

            case 1:
            	searchRoomAvailabilityMenu();
                pause();
                break;

            case 2:
                System.out.print("Enter booking ID: ");
                int bookingId = input.nextInt();
                input.nextLine();
                adminBooking.checkIn(bookingId);
                pause();
                break;

            case 3:
                System.out.print("Enter booking ID: ");
                bookingId = input.nextInt();
                input.nextLine();
                adminBooking.checkOut(bookingId);
                pause();
                break;

            case 4:
                displayBookingsByDate();
            //    input.nextLine(); 
                pause();
                break;

            case 5:
                displayBookingById();
            //    input.nextLine(); 
                pause();
                break; 
                
            case 6:
                addGuestMenu();
             //   input.nextLine(); 
                pause();
                break;
//
            case 7:
            	DisplayAvailableRoomsByDate();
           //     input.nextLine(); 
                pause();
                break;

            case 8:
                showEditRoomSubMenu();
         //       input.nextLine(); 
                break;
                
                
                case 9:
                    showReportSubMenu();
            //        input.nextLine(); 
                    break;
                    
                case 10:
                	System.out.print("Enter booking ID to cancel: ");
                    bookingId = input.nextInt();
                  //  input.nextLine();
                    adminBooking.cancelBooking(bookingId);
                    input.nextLine(); 

                    pause();
                    break;
                   
                    
                case 11:
                	 System.out.print("Enter booking ID to amend: ");
                	    int amendId = input.nextInt();

                	    Booking b = adminBooking.findBooking(amendId);

                	    if (b != null) {
                	        amendBookingSubMenu(b);   
                	    } else {
                	        System.out.println("Booking not found.");
                	    }
                	    break;
                    

                case 12:
                	saveData();
                    break;

                case 0:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
   
     }
    
    
    
    private void showReportSubMenu() {

        boolean running = true;

        while (running) {
            System.out.println("\n--- Report Generator ---");
            System.out.println("1. Top 10 Visitors");
            System.out.println("2. Top 10 Highest Paying Guests");
            System.out.println("3. Most Popular Rooms");
            System.out.println("4. Most Popular Room Types");
            System.out.println("5. Occupancy rates by period");

            System.out.println("6. Back");

            int choice = input.nextInt();
            input.nextLine(); 


            switch (choice) {

                case 1:
                    reportManager.showTopVisitors();
                
                 //   input.nextLine(); 
                    pause();
                    break;

                case 2:
                    reportManager.showTopPayments();
                //    input.nextLine(); 
                    pause();
                    break;

                case 3:
                    reportManager.showPopularRooms();
                    input.nextLine(); 
                    pause();
                    break;

                case 4:
                    reportManager.showPopularRoomTypes();
                  //  input.nextLine(); 
                    pause();
                    break;

                case 5:
                //	input.nextLine(); // only if previous input was nextInt()

                    System.out.print("Enter rate start date (dd-MM-yyyy): ");
                    String start = input.nextLine().trim();

                    System.out.print("Enter rate end date (dd-MM-yyyy): ");
                    String end = input.nextLine().trim();

                    LocalDate startRate;
                    LocalDate endRate;

                    try {
                        startRate = LocalDate.parse(start, formatter);
                        endRate = LocalDate.parse(end, formatter);
                    } catch (Exception e) {
                        System.out.println("Invalid date format. Please use dd-MM-yyyy.");
                        return;
                    }

                    double occ = reportManager.calculateOccupancy(startRate, endRate);
                    System.out.println("Occupancy: " + occ);
                    pause();

                  
                    break;

                    
                case 6:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
    
    // show occupancy rates method
    // Submenu for amend/remove
    private void showEditRoomSubMenu() {

        boolean editing = true;

        while (editing) {

            System.out.println("\n--- Edit Room Submenu ---");
            System.out.println("1. Amend a room");
            System.out.println("2. Remove a room");
            System.out.println("3. Back to main menu");
            System.out.print("Choose an option: ");

            int choice = input.nextInt();
            input.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    amendRoomMenu();
                    break;

                case 2:
                    removeRoomMenu();
                    break;

                case 3:
                    editing = false;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    
    private void amendRoomMenu() {

        System.out.print("Enter room number to amend: ");
        int roomNumber = input.nextInt();
        input.nextLine();

        System.out.print("Enter new room type: ");
        String newType = input.nextLine();

        System.out.print("Enter new room price: ");
        double newPrice = input.nextDouble();

        boolean success = adminBooking.amendRoom(roomNumber, newType, newPrice);

        if (!success) {
            System.out.println("Room not found.");
        }
    }
    
    // submenu for amend booking
    
    public void amendBookingSubMenu(Booking originalBooking) {
    	int choice = -1;
    	while (choice != 9) {

    	    System.out.println("\n--- Amend Booking Menu ---");
    	    System.out.println("1. Change check-in date");
    	    System.out.println("2. Change check-out date");
    	    System.out.println("3. Change payment amount");
    	    System.out.println("4. Change payment status");
    	    System.out.println("5. Change active status");
    	    System.out.println("6. Change room details");
    	    System.out.println("7. Change guest details");
    	    System.out.println("8. Save changes");
    	    System.out.println("9. Back");
    	    System.out.print("Enter choice: ");

    	    if (!input.hasNextInt()) {
    	        input.nextLine();
    	        System.out.println("Invalid input.");
    	        continue;
    	    }

    	    choice = input.nextInt();
    	    input.nextLine();

    	    switch (choice) {

    	        case 1:
    	            System.out.print("Enter new check-in date (dd-MM-yyyy): ");
    	            originalBooking.setCheckInDate(LocalDate.parse(input.nextLine(), formatter));
    	            break;

    	        case 2:
    	            System.out.print("Enter new check-out date (dd-MM-yyyy): ");
    	            originalBooking.setCheckOutDate(LocalDate.parse(input.nextLine(), formatter));
    	            break;

    	        case 3:
    	            System.out.print("Enter new payment amount: ");
    	            originalBooking.setPaymentAmount(input.nextDouble());
    	            input.nextLine();
    	            break;

    	        case 4:
    	            System.out.print("Is booking paid? (true/false): ");
    	            originalBooking.setPaid(input.nextBoolean());
    	            input.nextLine();
    	            break;

    	        case 5:
    	            System.out.print("Is booking active? (true/false): ");
    	            originalBooking.setAsActive(input.nextBoolean());
    	            input.nextLine();
    	            break;

    	        case 6:
    	            amendRoomDetails(originalBooking.getRoom());
    	            break;

    	        case 7:
    	            amendGuestDetails(originalBooking.getGuest());
    	            break;

    	        case 8:
    	            adminBooking.saveBookings();
    	            System.out.println("Booking updated successfully.");
    	            break;

    	        case 9:
    	            System.out.println("Returning...");
    	            break;

    	        default:
    	            System.out.println("Invalid choice.");
    	    }
    	}
    	
    }
    	
    	
    	
    	
    	
    private void amendRoomDetails(Room room) {

        System.out.println("\n--- Amend Room Details ---");
        System.out.println("1. Change room number");
        System.out.println("2. Change room type");
        System.out.println("3. Change room price");
        System.out.println("4. Back");
        System.out.print("Enter choice: ");

        int choice = input.nextInt();
        input.nextLine();

        switch (choice) {

            case 1:
                System.out.print("Enter new room number: ");
                room.setRoomNumber(input.nextInt());
                input.nextLine();
                break;

            case 2:
                System.out.print("Enter new room type: ");
                room.setRoomType(input.nextLine());
                break;

            case 3:
                System.out.print("Enter new room price: ");
                room.setRoomPrice(input.nextDouble());
                input.nextLine();
                break;

            case 4:
                return;

            default:
                System.out.println("Invalid choice.");
        }
    }
    
    private void amendGuestDetails(Guest guest) {

        System.out.println("\n--- Amend Guest Details ---");
        System.out.println("1. Change guest name");
        System.out.println("2. Change contact number");
        System.out.println("3. Change email");
        System.out.println("4. Change personal ID");
        System.out.println("5. Change loyalty points");
        System.out.println("6. Change loyalty tier");
        System.out.println("7. Back");
        System.out.print("Enter choice: ");

        int choice = input.nextInt();
        input.nextLine();

        switch (choice) {

            case 1:
                System.out.print("Enter new name: ");
                guest.setGuestName(input.nextLine());
                break;

            case 2:
                System.out.print("Enter new contact number: ");
                guest.setContactNumber(input.nextLine());
                break;

            case 3:
                System.out.print("Enter new email: ");
                guest.setEmail(input.nextLine());
                break;

            case 4:
                System.out.print("Enter new personal ID: ");
                guest.setPersonalId(input.nextLine());
                break;

            case 5:
                System.out.print("Enter new loyalty points: ");
                guest.setLoyaltyPoints(input.nextInt());
                input.nextLine();
                break;

            case 6:
                System.out.print("Enter new loyalty tier: ");
                guest.setLoyaltyTier(input.nextLine());
                break;

            case 7:
                return;

            default:
                System.out.println("Invalid choice.");
        }
    }
    
    
    // Remove room
    private void removeRoomMenu() {

        System.out.print("Enter room number to remove: ");
        int roomNumber = input.nextInt();

        boolean success = adminBooking.removeRoom(roomNumber);

        if (!success) {
            System.out.println("Room not found.");
        }
    }
    
    
    
    
    
    
    
    
    
}
        






