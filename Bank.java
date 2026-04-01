import java.util.HashMap;
import java.util.Scanner;

class Bank {
    private HashMap<Integer, Account> accounts = new HashMap<>();
    private Scanner sc = new Scanner(System.in);

    // Create Account
    public void createAccount() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Set PIN: ");
        int pin = sc.nextInt();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        Account acc = new Account(accNo, name, pin, balance);
        accounts.put(accNo, acc);

        System.out.println("✅ Account created successfully!");
    }

    // Login
    private Account login() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        Account acc = accounts.get(accNo);

        if (acc != null && acc.getPin() == pin) {
            return acc;
        } else {
            System.out.println("❌ Invalid credentials!");
            return null;
        }
    }

    // Operations Menu
    public void performOperations() {
        Account acc = login();

        if (acc == null) return;

        int choice;

        do {
            System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Logout");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("💰 Balance: ₹" + acc.getBalance());
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    acc.deposit(sc.nextDouble());
                    break;

                case 3:
                    System.out.print("Enter amount: ");
                    if (acc.withdraw(sc.nextDouble())) {
                        System.out.println("✅ Withdrawal successful!");
                    } else {
                        System.out.println("❌ Insufficient balance!");
                    }
                    break;

                case 4:
                    System.out.println("👋 Logged out!");
                    break;

                default:
                    System.out.println("⚠ Invalid choice!");
            }

        } while (choice != 4);
    }
}