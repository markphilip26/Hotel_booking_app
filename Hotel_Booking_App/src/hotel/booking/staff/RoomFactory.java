package hotel.booking.staff;

 public class RoomFactory {

    // Method to generate rooms and room types:
 
	
	public static Room[] generateRooms() {

		
		
	    Room[] rooms = new Room[100];
	    int index = 0;

	    for (int floor = 1; floor <= 10; floor++) {

	        // create 4 standard rooms
	        for (int i = 1; i <= 4; i++) {
	            int roomNumber = floor * 100 + i;
	            rooms[index++] = new Room(roomNumber, "Standard", 150);
	        }

	        // and 3 economy rooms
	        for (int i = 5; i <= 7; i++) {
	            int roomNumber = floor * 100 + i;
	            rooms[index++] = new Room(roomNumber, "Economy", 100);
	        }

	        // plus 3 luxury rooms
	        for (int i = 8; i <= 10; i++) {
	            int roomNumber = floor * 100 + i;
	            rooms[index++] = new Room(roomNumber, "Luxury", 200);
	        }
	    }

	    return rooms;
	}
}
