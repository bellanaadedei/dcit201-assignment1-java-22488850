// Name: ISABELLA NAA DEDEI GODSON-AMAMOO
// Student ID: 22488850
// Question: 1 - Encapsulation (MoMoWallet)

public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private final String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (ownerName == null || ownerName.isBlank()) {
            throw new IllegalArgumentException("Owner name is required.");
        }
        if (!isValidPhone(phoneNumber)) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0.");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits.");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
        this.withdrawnToday = 0;
        this.transactionCount = 0;
    }

    
    private static boolean isValidPhone(String phone) {
        return phone != null && phone.matches("0\\d{9}");
    }

    private static boolean isValidPin(String pin) {
        return pin != null && pin.matches("\\d{4}");
    }

    private boolean pinMatches(String attempt) {
        return attempt != null && attempt.equals(pin);
    }

    
    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!pinMatches(pin)) return false;                       // wrong PIN
        if (amount <= 0) return false;                            // invalid amount
        if (amount > balance) return false;                       // not enough money
        if (withdrawnToday + amount > DAILY_LIMIT) return false;  // daily limit
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this || to.phoneNumber.equals(this.phoneNumber)) {
            return false;
        }
        // withdraw() checks PIN, amount, balance and daily limit for us
        if (!withdraw(amount, pin)) {
            return false;
        }
        return to.deposit(amount);
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pinMatches(oldPin) || !isValidPin(newPin)) {
            return false;
        }
        this.pin = newPin;
        return true;
    }

    
    public String getOwnerName() { return ownerName; }
    public String getPhoneNumber() { return phoneNumber; }
    public double getBalance() { return balance; }
    public int getTransactionCount() { return transactionCount; }

    
    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }
}
