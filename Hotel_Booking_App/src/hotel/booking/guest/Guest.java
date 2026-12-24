package hotel.booking.guest;

public class Guest {

	private static int guestCounter = 1000;
    private int guestId;
    private String name;
    private String contactNumber;
    private String email;
    private String personalID;
    private int loyaltyPoints;
    private String loyaltyTier;
    private String password; 

    public Guest(String name, String contactNumber, String email, 
    		     String personalID) {
    	
        this.guestId = guestCounter++;     
        this.name = name;
        this.contactNumber = contactNumber;
        this.email = email;
        this.personalID = personalID;
        this.loyaltyPoints = 0;
        this.loyaltyTier = "None";
        
    }
    
    // second constructor when loading from csv (with password
    public Guest(int guestId,
            String name,
            String contactNumber,
            String email,
            String personalID,
            int loyaltyPoints,
            String loyaltyTier,
            String password) {

   this.guestId = guestId;
   this.name = name;
   this.contactNumber = contactNumber;
   this.email = email;
   this.personalID = personalID;
   this.loyaltyPoints = loyaltyPoints;
   this.loyaltyTier = loyaltyTier;

   // IMPORTANT: password is already hashed when loading
   this.password = password;
   if (guestId >= guestCounter) {
       guestCounter = guestId + 1;
   }
}

    // Getters
    public String getName() { return name; }
    public String getContactNumber() { return contactNumber; }
    public String getEmail() { return email; }
    public String getPersonalId() { return personalID; }
    public int getGuestId() { return guestId; }
    public int getLoyaltyPoints() { return loyaltyPoints; }
    public String getLoyaltyTier() { return loyaltyTier; }
    public String getPassword() { return password; }

    // Setters
    public void setGuestId(int id) { this.guestId = id; }
    public void setGuestName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setContactNumber(String number) { this.contactNumber = number; }
    public void setLoyaltyPoints(int points) { this.loyaltyPoints = points; }
    public void setPersonalId(String id) { this.personalID = id; }

    
	/*
	 * public void setGuestId(int guestId) { this.guestId = guestId; }
	 */
    
    
    public void setPassword(String password) {this.password = password; }

    public void setLoyaltyTier(String loyaltyTier) {
        this.loyaltyTier = loyaltyTier;
    }

    // -------------------------
    // Loyalty System
    // -------------------------
    public void addLoyaltyPoints(int points) {
        this.loyaltyPoints += points;
        updateTier();
    }

    private void updateTier() {
        if (loyaltyPoints >= 1000) loyaltyTier = "Gold";
        else if (loyaltyPoints >= 500) loyaltyTier = "Silver";
        else if (loyaltyPoints >= 100) loyaltyTier = "Bronze";
        else loyaltyTier = "None";
    }
}



/* package hotel.booking.admin;

public class Guest {

    private int guestId;
    private String name;
    private String contactNumber;
    private String email;
    private String personalID;

    private int loyaltyPoints;
    private String loyaltyTier;

    private int passwordHash;

    // ----------------------------------------------------
    // Constructors
    // ----------------------------------------------------

    // Used when loading from CSV (no personalID stored in bookings.csv)
    public Guest(int guestId, String name, String contactNumber, String email) {
        this.guestId = guestId;
        this.name = name;
        this.contactNumber = contactNumber;
        this.email = email;
        this.personalID = "";
        this.loyaltyPoints = 0;
        updateTier();
    }

    // Used when creating a new guest (full details)
    public Guest(int guestId, String name, String contactNumber, String email, String personalID) {
        this.guestId = guestId;
        this.name = name;
        this.contactNumber = contactNumber;
        this.email = email;
        this.personalID = personalID;
        this.loyaltyPoints = 0;
        updateTier();
    }

    // ----------------------------------------------------
    // Loyalty System
    // ----------------------------------------------------

    public void addLoyaltyPoints(int points) {
        this.loyaltyPoints += points;
        updateTier();
    }

    private void updateTier() {
        if (loyaltyPoints >= 1000) {
            loyaltyTier = "Platinum";
        } else if (loyaltyPoints >= 500) {
            loyaltyTier = "Gold";
        } else if (loyaltyPoints >= 250) {
            loyaltyTier = "Silver";
        } else {
            loyaltyTier = "Bronze";
        }
    }

    // ----------------------------------------------------
    // Password Hash
    // ----------------------------------------------------

    public void setPasswordHash(int hash) {
        this.passwordHash = hash;
    }

    public int getPasswordHash() {
        return passwordHash;
    }

    // ----------------------------------------------------
    // Getters
    // ----------------------------------------------------

    public int getGuestId() {
        return guestId;
    }

    public String getName() {
        return name;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getPersonalID() {
        return personalID;
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public String getLoyaltyTier() {
        return loyaltyTier;
    }

    // ----------------------------------------------------
    // Setters (only where needed)
    // ----------------------------------------------------

    public void setLoyaltyTier(String loyaltyTier) {
        this.loyaltyTier = loyaltyTier;
    }
    
    
    public void setPersonalID(String personalID) {
        this.personalID = personalID;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}



/* package hotel.booking.admin;

public class Guest {

    private int guestId;
    private String name;
    private String contactNumber;
    private String email;
    private String personalID;

    private int loyaltyPoints;
    private String loyaltyTier;

    private int passwordHash;

    public Guest(int guestId, String name, String contactNumber, String email, String personalID) {
        this.guestId = guestId;
        this.name = name;
        this.contactNumber = contactNumber;
        this.email = email;
        this.personalID = personalID;

        this.loyaltyPoints = 0;
        this.loyaltyTier = "None";
    }

    public int getGuestId() { return guestId; }
    public String getName() { return name; }
    public String getContactNumber() { return contactNumber; }
    public String getEmail() { return email; }
    public String getPersonalID() { return personalID; }

    public int getPasswordHash() { return passwordHash; }
    public void setPasswordHash(int passwordHash) { this.passwordHash = passwordHash; }

    public void addLoyaltyPoints(int points) {
        loyaltyPoints += points;
        updateTier();
    }

    private void updateTier() {
        if (loyaltyPoints >= 1000) loyaltyTier = "Gold";
        else if (loyaltyPoints >= 500) loyaltyTier = "Silver";
        else if (loyaltyPoints >= 100) loyaltyTier = "Bronze";
        else loyaltyTier = "None";
    }

    public int getLoyaltyPoints() { return loyaltyPoints; }
    public String getLoyaltyTier() { return loyaltyTier; }
}


/*package hotel.booking.admin;

public class Guest {

    private int guestId;            // internal auto-increment ID
    private String name;
    private String contactNumber;
    private String email;
    private String personalID;      // passport / national ID
    private int loyaltyPoints;
    private String loyaltyTier;
    private String password;        // hashed password

    public Guest(int guestId, String name, String contactNumber, String email, String personalID) {
        this.guestId = guestId;
        this.name = name;
        this.contactNumber = contactNumber;
        this.email = email;
        this.personalID = personalID;
        this.loyaltyPoints = 0;
        this.loyaltyTier = "None";
    }

    // -------------------------
    // Getters and Setters
    // -------------------------

    public int getGuestId() {
        return guestId;
    }

    public String getName() {
        return name;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getPersonalID() {
        return personalID;
    }

    public void setPersonalID(String personalID) {
        this.personalID = personalID;
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public String getLoyaltyTier() {
        return loyaltyTier;
    }

    public void addLoyaltyPoints(int points) {
        this.loyaltyPoints += points;
        updateTier();
    }

    private void updateTier() {
        if (loyaltyPoints >= 1000) {
            loyaltyTier = "Gold";
        } else if (loyaltyPoints >= 500) {
            loyaltyTier = "Silver";
        } else if (loyaltyPoints >= 100) {
            loyaltyTier = "Bronze";
        } else {
            loyaltyTier = "None";
        }
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}


/*package hotel.booking.admin;

public class Guest {
    private int guestId;
    private String name;
    private String contactNumber;
    private String email;
    private int loyaltyPoints;
    private String loyaltyTier;

    public Guest(int guestId, String name, String contactNumber, String email) {
        this.guestId = guestId;
        this.name = name;
        this.contactNumber = contactNumber;
        this.email = email;
        this.loyaltyPoints = 0; // start with zero points
        this.loyaltyTier = "Bronze"; // default tier
    }

    public int getGuestId() {
        return guestId;
    }

    public String getName() {
        return name;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getEmail() {
        return email;
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public String getLoyaltyTier() {
        return loyaltyTier;
    }

    // Add points (e.g., after a booking)
    public void addLoyaltyPoints(int points) {
        if (points > 0) {
            loyaltyPoints += points;
            updateLoyaltyTier();
        }
    }

    // Deduct points (e.g., for rewards redemption)
    public void redeemPoints(int points) {
        if (points > 0 && points <= loyaltyPoints) {
            loyaltyPoints -= points;
            updateLoyaltyTier();
        }
    }

    // Update tier based on points
    private void updateLoyaltyTier() {
        if (loyaltyPoints >= 2000) {
            loyaltyTier = "Platinum";
        } else if (loyaltyPoints >= 1000) {
            loyaltyTier = "Gold";
        } else if (loyaltyPoints >= 500) {
            loyaltyTier = "Silver";
        } else {
            loyaltyTier = "Bronze";
        }
    }

  
    
    @Override
    public String toString() {
        return "Guest{" +
                "guestId=" + guestId +
                ", name='" + name + '\'' +
                ", contactNumber='" + contactNumber + '\'' +
                ", email='" + email + '\'' +
                ", loyaltyPoints=" + loyaltyPoints +
                ", loyaltyTier='" + loyaltyTier + '\'' +
                '}';
    }
} */