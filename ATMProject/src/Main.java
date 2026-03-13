import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ATM atm = new ATM();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Horizon Bank ATM ===");
        System.out.print("Account Number daalo: ");
        String accNumber = scanner.nextLine();

        if (atm.insertCard(accNumber)) {
            System.out.print("PIN daalo: ");
            String pin = scanner.nextLine();

            if (atm.verifyPin(pin)) {
                System.out.println("Login successful!");

                // ⬅️ MENU YAHAN ANDAR HAI
                boolean running = true;
                while (running) {
                    System.out.println("\n--- MENU ---");
                    System.out.println("1. Balance Check");
                    System.out.println("2. Withdraw");
                    System.out.println("3. Deposit");
                    System.out.println("4. Exit");
                    System.out.print("Option chuno: ");

                    String choice = scanner.nextLine();

                    switch (choice) {
                        case "1":
                            System.out.println("Balance: " + atm.checkBalance());
                            break;
                        case "2":
                            System.out.print("Kitna nikalna hai: ");
                            double wAmount = Double.parseDouble(scanner.nextLine());
                            if (atm.withdraw(wAmount))
                                System.out.println("Paisa nikal gaya!");
                            else
                                System.out.println("Insufficient balance!");
                            break;
                        case "3":
                            System.out.print("Kitna daalna hai: ");
                            double dAmount = Double.parseDouble(scanner.nextLine());
                            if (atm.deposit(dAmount))
                                System.out.println("Paisa dal gaya!");
                            break;
                        case "4":
                            atm.ejectCard();
                            running = false;
                            System.out.println("Shukriya! Khuda Hafiz!");
                            break;
                        default:
                            System.out.println("Galat option!");
                    }
                }

            } else {
                System.out.println("Galat PIN!");
            }
        } else {
            System.out.println("Account nahi mila!");
        }

    } // ⬅️ main() band
} // ⬅️ class band