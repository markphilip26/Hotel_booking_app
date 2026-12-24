package hotel.booking;

// import java.time.YearMonth;

/* public class PaymentProcessor {

    public Payment processPayment(String bookingId, double amount, String cardNumber, int expiryMonth, int expiryYear, String cvv) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than zero.");
        }

        boolean isCardValid = isValidLuhn(cardNumber);
        boolean isNotExpired = isValidExpiry(expiryMonth, expiryYear);
        boolean isCvvValid = isValidCvv(cvv);

        if (isCardValid && isNotExpired && isCvvValid) {
            return new Payment(bookingId, amount, cardNumber, "SUCCESS");
        } else {
            return new Payment(bookingId, amount, cardNumber, "FAILED");
        }
    }

    // Luhn Algorithm to validate credit card numbers
    public boolean isValidLuhn(String cardNumber) {
        if (cardNumber == null) return false;
        String cleanNumber = cardNumber.replaceAll("\\s+|-", "");
        
        if (!cleanNumber.matches("\\d{13,19}")) {
            return false;
        }

        int sum = 0;
        boolean alternate = false;
        for (int i = cleanNumber.length() - 1; i >= 0; i--) {
            int digit = Character.getNumericValue(cleanNumber.charAt(i));
            if (alternate) {
                digit *= 2;
                if (digit > 9) {
                    digit -= 9;
                }
            }
            sum += digit;
            alternate = !alternate;
        }
        return (sum % 10 == 0);
    }

    public boolean isValidExpiry(int month, int year) {
        if (month < 1 || month > 12) return false;
        YearMonth expiryDate = YearMonth.of(year, month);
        return !expiryDate.isBefore(YearMonth.now());
    }

    public boolean isValidCvv(String cvv) {
        return cvv != null && cvv.matches("\\d{3,4}");
    }
} */