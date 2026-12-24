package hotel.booking;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import hotel.booking.guest.Guest;
import hotel.booking.staff.Room;

public class Booking {

    private static int bookingCounter = 1000;
    private final int bookingId;
    private Guest guest;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private Room room;
    private double paymentAmount;
    private boolean active;
    private boolean paid;

   /* public Booking(Guest guest,
                   LocalDate checkInDate,
                   LocalDate checkOutDate,
                   Room room,
                  
                   boolean active,
                   boolean paid) {

        if (checkOutDate.isBefore(checkInDate)) {
            throw new IllegalArgumentException("Check-out date cannot be before check-in date.");
        }

        this.bookingId = bookingCounter++;
        this.guest = guest;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.room = room;
        this.paymentAmount = calculateTotalCost();
        this.active = active;
        this.paid = paid;
    } */
    
    public Booking(Guest guest,
            LocalDate checkInDate,
            LocalDate checkOutDate,
            Room room,
            double paymentAmount,
            boolean active,
            boolean paid) {

 this.bookingId = bookingCounter++;  
 this.guest = guest;
 this.checkInDate = checkInDate;
 this.checkOutDate = checkOutDate;
 this.room = room;
 this.paymentAmount = paymentAmount;
 this.active = active;
 this.paid = paid;
// System.out.println("Constructor used → paymentAmount = " + paymentAmount);
}

    public Booking(int bookingId,
                   Guest guest,
                   LocalDate checkInDate,
                   LocalDate checkOutDate,
                   Room room,
                   double paymentAmount,
                   boolean active,
                   boolean paid) {

        this.bookingId = bookingId;
        this.guest = guest;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.room = room;
        this.paymentAmount = paymentAmount;
        this.active = active;
        this.paid = paid;
      //  System.out.println("Constructor used → paymentAmount = " + paymentAmount);
        if (bookingId >= bookingCounter) {
            bookingCounter = bookingId + 1;
        }
    }

    // Getters
    public int getBookingId() { return bookingId; }
    public Guest getGuest() { return guest; }
    public LocalDate getCheckInDate() { return checkInDate; }
    public LocalDate getCheckOutDate() { return checkOutDate; }
    public Room getRoom() { return room; }
    public double getPaymentAmount() { return paymentAmount; }

    public boolean isActive() { return active; }
    public boolean isPaid() { return paid; }

    // Setters and related methods
    public static void setBookingCounter(int value) {
        bookingCounter = value;
    }
    public void setCheckInDate(LocalDate date) { this.checkInDate = date; }
    public void setCheckOutDate(LocalDate date) { this.checkOutDate = date; }

    public void setPaid(boolean paid) {
    	
        this.paid = paid;
    }
    
    public void markAsPaid() {
        paid = true;
        System.out.println("Booking " + bookingId + " marked as paid.");
    }

    // Set active
    public void setAsActive(boolean active) {
        this.active = active;
    }    
    
    // Set active for check in
    public boolean setActive() {
        if (active) {
            System.out.println("Booking is already checked in.");
            return false;
        }
        active = true;
        return true;
    }

    public boolean setInactive() {
        if (!active) {
            System.out.println("Booking is already checked out.");
            return false;
        }
        active = false;
        return true;
    }

    public long getStayDuration() {
        return java.time.temporal.ChronoUnit.DAYS.between(checkInDate, checkOutDate);
    }
    

    
    public double calculateTotalCost() {
        long nights = ChronoUnit.DAYS.between(checkInDate, checkOutDate);
        return room.getRoomPrice() * nights;
    }
    
    public void setPaymentAmount(double amount) { this.paymentAmount = amount; }
  

	
	
	
	
   
	
	

}
