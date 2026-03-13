public class Transaction {

    // Step 1: Fields
    private String type;     // "DEPOSIT" ya "WITHDRAWAL"
    private double amount;
    private double balanceAfter;

    // Step 2: Constructor
public Transaction(String type, double amount, double balanceAfter) {
    this.type = type;
    this.amount = amount;
    this.balanceAfter = balanceAfter;
}
// Step 3: Transaction print karna
public String toString() {
    return type + " | Amount: " + amount + " | Balance: " + balanceAfter;
}

}