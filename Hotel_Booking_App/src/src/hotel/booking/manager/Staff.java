package hotel.booking.manager;

public class Staff {

	private static int staffCounter = 1000;
    private int staffId;
    private String name;
    private String contactNumber;
    private String email;
  ///  private String NatInsurance;
    private String password; 

    public Staff(String name, String contactNumber, String email, String password) {
    	
        this.staffId = staffCounter++;     
        this.name = name;
        this.contactNumber = contactNumber;
        this.email = email;       
    }
    
    // second constructor when loading from csv (with password
    public Staff(int staffId,
            String name,
            String contactNumber,
            String email,
            String password) {

   this.staffId = staffId;
   this.name = name;
   this.contactNumber = contactNumber;
   this.email = email;

   // IMPORTANT: password is already hashed when loading
   this.password = password;
   if (staffId >= staffCounter) {
       staffCounter = staffId + 1;
   }
}

    // Getters
    public int getStaffId() { return staffId; }

    public String getStaffName() { return name; }
    public String getStaffNumber() { return contactNumber; }
    public String getStaffEmail() { return email; }
    public String getPassword() { return password; }

    // Setters
    public void setStaffId(int id) { this.staffId = id; }
    public void setStaffName(String name) { this.name = name; }
    public void setStaffEmail(String email) { this.email = email; }
    public void setStaffNumber(String number) { this.contactNumber = number; }
    public void setStaffPassword(String password) {this.password = password; }

}