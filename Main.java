import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== BANK SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Login & Perform Operations");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    bank.createAccount();
                    break;

                case 2:
                    bank.performOperations();
                    break;

                case 3:
                    System.out.println("👋 Thank you!");
                    break;

                default:
                    System.out.println("⚠ Invalid choice!");
            }

        } while (choice != 3);
    }
}