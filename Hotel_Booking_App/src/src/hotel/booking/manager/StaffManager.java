package hotel.booking.manager;

import java.io.*;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import hotel.booking.BookingCSV;

public class StaffManager {

    private List<Staff> staffAll = new ArrayList<>();
    private BookingCSV storage; 
    private final String FILE_NAME = "staff.csv";

    public StaffManager() {
        storage = new BookingCSV(); //  initialise storage

        File file = new File(FILE_NAME);

        if (file.exists()) {
            try {
                staffAll = storage.loadStaff(FILE_NAME);
            } catch (IOException e) {
                e.printStackTrace();
                staffAll = new ArrayList<>();
            }
        } else {
            staffAll = new ArrayList<>();
            saveStaff();
        }
    }

    // Add a new staff member
    public Staff addStaff(String name, String contactNumber, String email, String password) {

        if (findStaffByEmail(email) != null) {
            System.out.println("Staff member with this email already exists.");
            return null;
        }

        Staff staff = new Staff(name, contactNumber, email, password);

        if (password != null && !password.isEmpty()) {
            staff.setStaffPassword(hashPassword(password));
        }

        staffAll.add(staff);
        saveStaff();
        return staff;
    }

    
    // validate password
    public boolean validatePassword(Staff staff, String inputPassword) {
        String hashedInput = hashPassword(inputPassword);
        return hashedInput.equals(staff.getPassword());
    }
    
    
    // Find guest by email
    public Staff findStaffByEmail(String email) {
        for (Staff g : staffAll) {
            if (g.getStaffEmail().equalsIgnoreCase(email)) {
                return g;
            }
        }
        return null;
    }

    // Find guest by ID
    public Staff findStaffById(int id) {
        for (Staff g : staffAll) {
            if (g.getStaffId() == id) {
                return g;
            }
        }
        return null;
    }
    
    public Staff findSaffByEmail(String email) {
        for (Staff g : staffAll) {
            if (g.getStaffEmail() == email) {
                return g;
            }
        }
        return null;
    }

    // Update password
    public boolean updatePassword(int staffId, String newPassword) {
        Staff staff = findStaffById(staffId);
        if (staff == null) return false;

        staff.setStaffPassword(hashPassword(newPassword));
        saveStaff();
        return true;
    }

    // Verify login
    public boolean verifyLogin(String email, String password) {
        Staff staff = findStaffByEmail(email);
        if (staff == null || staff.getPassword() == null) return false;

        return staff.getPassword().equals(hashPassword(password));
    }

   
    public void saveStaff() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {

            pw.println("staffId,name,contactNumber,email,password");

            for (Staff g : staffAll) {
                pw.println(
                    g.getStaffId() + "," +
                    g.getStaffName() + "," +
                    g.getStaffNumber() + "," +
                    g.getStaffEmail() + "," +
                    (g.getPassword() == null ? "" : g.getPassword())
                );
            }

        } catch (IOException e) {
            System.out.println("Error saving staff: " + e.getMessage());
        }
    }

	

    // Simple SHA-256 hashing method following research
    
    private String hashPassword(String password) {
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
    
    
    
}

