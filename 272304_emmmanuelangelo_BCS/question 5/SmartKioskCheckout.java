
import java.util.Scanner;

public class SmartKioskCheckout {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("===== SMART KIOSK CHECKOUT =====");
        System.out.println("1. Data Bundle - UGX 5,000");
        System.out.println("2. Voice Combo - UGX 10,000");
        System.out.println("3. Fiber Top-Up - UGX 25,000");

        int choice;
        double price = 0;
        double discount = 0;
        double payable;
        double balance;
        boolean verified;

        System.out.print("Enter your package choice: ");
        choice = input.nextInt();

        switch (choice) {

            case 1:
                price = 5000;
                System.out.println("Selected: Data Bundle");
                break;

            case 2:
                price = 10000;
                System.out.println("Selected: Voice Combo");
                break;

            case 3:
                price = 25000;
                System.out.println("Selected: Fiber Top-Up");
                break;

            default:
                System.out.println("Invalid package choice. Exiting...");
                input.close();
                return;
        }

        System.out.print("Are you a verified student? (true/false): ");
        verified = input.nextBoolean();

        System.out.print("Enter your wallet balance: UGX ");
        balance = input.nextDouble();

        if (verified) {

            if (price >= 10000) {

                discount = price * 0.12;

                System.out.println("Student discount applied!");

            } else {

                System.out.println("Package does not qualify for discount.");
            }

        } else {

            System.out.println("Student verification not successful.");
        }

        payable = price - discount;

        System.out.println("\n===== PAYMENT DETAILS =====");
        System.out.println("Package Price: UGX " + price);
        System.out.println("Discount: UGX " + discount);
        System.out.println("Amount Payable: UGX " + payable);

        if (balance >= payable) {

            balance = balance - payable;

            System.out.println("\nPayment successful!");
            System.out.println("Remaining Wallet Balance: UGX " + balance);

        } else {

            System.out.println("\nInsufficient funds!");
            System.out.println("Please top up your wallet.");
        }

        input.close();
    }
}
