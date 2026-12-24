package hotel.booking.staff;

public class Room {
 private int roomNumber;
 private String roomType;
 private double roomPrice;

 public Room(int roomNumber, String roomType, double roomPrice) {
 this.roomNumber = roomNumber;
 this.roomType = roomType.toLowerCase(); // standardise entries
 this.roomPrice = roomPrice;

 }

 // getters
 public int getRoomNumber() { return roomNumber; }
 public String getRoomType() { return roomType; }
 public double getRoomPrice() { return roomPrice; }

 // Setters
 public void setRoomNumber(int number) {  this.roomNumber = number; }
 public void setRoomType(String type) { this.roomType = type; }
 public void setRoomPrice(double price) {this.roomPrice = price;} 
 
}

 