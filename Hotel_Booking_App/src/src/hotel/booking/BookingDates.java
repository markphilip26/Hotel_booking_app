package hotel.booking;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class BookingDates {
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    // Method to read and validate dates
    public void readDates(Scanner scanner) {
        checkInDate = readDate(scanner, "Enter check-in date (dd-MM-yyyy): ", LocalDate.now(), null);
        checkOutDate = readDate(scanner, "Enter check-out date (dd-MM-yyyy): ", checkInDate.plusDays(1), checkInDate);
    }

    // Generic date reader with validation
    private LocalDate readDate(Scanner scanner, String prompt, LocalDate minDate, LocalDate compareDate) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                LocalDate date = LocalDate.parse(input, FORMATTER);

                if (date.isBefore(minDate)) {
                    System.out.println("Date must be on or after " + minDate + ". Please try again.");
                    continue;
                }

                if (compareDate != null && (date.isBefore(compareDate) || date.equals(compareDate))) {
                    System.out.println("Check-out date must be after check-in date. Please try again.");
                    continue;
                }

                return date;
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please try again.");
            }
        }
    }

    // Getters
    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    // Optional: calculate number of nights
    public long getNumberOfNights() {
        return java.time.temporal.ChronoUnit.DAYS.between(checkInDate, checkOutDate);
    }
}
