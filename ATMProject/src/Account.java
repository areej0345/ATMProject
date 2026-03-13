public class Account {

    // Step 1: Fields
    private String accountNumber;
    private String holderName;
    private String pin;
    private double balance;

    // Step 2: Constructor
    public Account(String accountNumber, String holderName, String pin, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.pin = pin;
        this.balance = balance;
    }

    // Step 3: PIN verify karo
    public boolean verifyPin(String inputPin) {
        return this.pin.equals(inputPin);  // yahan tu likh
    }
public String getAccountNumber() {
    return accountNumber;
}
    // Step 4: Balance return karo
    public double getBalance() {
        return balance;  // yahan tu likh
    }
public void deductBalance(double amount) {
    this.balance -= amount;
}

public void addBalance(double amount) {
    this.balance += amount;
}
}