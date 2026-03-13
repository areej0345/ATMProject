import java.util.ArrayList;

public class ATM {

    // Step 1: Fields
    private Account currentAccount;   // jo account logged in hai
    private Session session;          // current session state
    private ArrayList<Account> accounts;  // sab accounts ka list
    private ArrayList<Transaction> transactions; // sab transactions

    // Step 2: Constructor
public ATM() {
    this.session = new Session();
    this.accounts = new ArrayList<>();
    this.transactions = new ArrayList<>();

    // Step 3: Kuch demo accounts banao
    accounts.add(new Account("1111", "Ali Khan",    "1234", 5000));
    accounts.add(new Account("2222", "Sara Ahmed",  "5678", 12000));
    accounts.add(new Account("3333", "Usman Raza",  "0000", 800));
}
// Step 4: Card insert karna
public boolean insertCard(String accountNumber) {
    for (Account acc : accounts) {
        if (acc.getAccountNumber().equals(accountNumber)) {
            currentAccount = acc;
            session.setState(Session.State.PIN_ENTRY);
            return true;
        }
    }
    return false;
}
// Step 5: PIN verify karna
public boolean verifyPin(String inputPin) {
    if (session.getState() == Session.State.PIN_ENTRY) {
        if (currentAccount.verifyPin(inputPin)) {
            session.setState(Session.State.AUTHENTICATED);
            return true;
        }
    }
    return false;
}
// Step 6: Balance check karna
public double checkBalance() {
    if (session.getState() == Session.State.AUTHENTICATED) {
        return currentAccount.getBalance();
    }
    return -1;
}
// Step 7: Paisa nikalna
public boolean withdraw(double amount) {
    if (session.getState() == Session.State.AUTHENTICATED) {
        if (amount > 0 && amount <= currentAccount.getBalance()) {
            currentAccount.deductBalance(amount);
            transactions.add(new Transaction("WITHDRAWAL", amount, currentAccount.getBalance()));
            return true;
        }
    }
    return false;
}
// Step 8: Paisa daalna
public boolean deposit(double amount) {
    if (session.getState() == Session.State.AUTHENTICATED) {
        if (amount > 0) {
            currentAccount.addBalance(amount);
            transactions.add(new Transaction("DEPOSIT", amount, currentAccount.getBalance()));
            return true;
        }
    }
    return false;
}
// Step 9: Card wapas karna / logout
public void ejectCard() {
    currentAccount = null;
    session.setState(Session.State.IDLE);
}
}