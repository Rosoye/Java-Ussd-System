import java.util.Scanner;

// USSD-style menu simulation in JAVA
public class MTNServices {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        mainMenu();
    }

    static void mainMenu() {
        while (true) {
            System.out.println("\nWelcome To MTN Services");
            System.out.println("1. Data Plans");
            System.out.println("2. Airtime Services");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            System.out.print("Select An Option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> dataMenu();
                case "2" -> airtimeMenu();
                case "3" -> System.out.println("Your Balance is: 2500");
                case "4" -> {
                    System.out.println("Thank You For Using MTN");
                    return;
                }
                default -> System.out.println("Invalid Choice, try again.");
            }
        }
    }

    static void airtimeMenu() {
        while (true) {
            System.out.println("\n--- AIRTIME SERVICES ---");
            System.out.println("1. Recharge Airtime");
            System.out.println("2. Transfer Airtime");
            System.out.println("3. Back");

            System.out.print("Select An Option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> {
                    System.out.print("Enter Recharge Amount: ");
                    String amount = scanner.nextLine();
                    System.out.println("You have successfully recharged " + amount + " Airtime");
                }
                case "2" -> {
                    System.out.print("Enter Recipient's Number: ");
                    String number = scanner.nextLine();
                    System.out.print("Enter amount to be transferred: ");
                    String amount = scanner.nextLine();
                    System.out.println("You have successfully transferred " + amount + " Airtime to " + number);
                }
                case "3" -> { return; }
                default -> System.out.println("Invalid Choice, try again.");
            }
        }
    }

    static void dataMenu() {
        while (true) {
            System.out.println("\n--- DATA PLANS ---");
            System.out.println("1. Daily Data Plans (100)");
            System.out.println("2. Weekly Data Plans (500)");
            System.out.println("3. Monthly Data Plans (1500)");
            System.out.println("4. Back");

            System.out.print("Select An Option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> System.out.println("You have successfully subscribed to the daily plan");
                case "2" -> System.out.println("You have successfully subscribed to the weekly plan");
                case "3" -> System.out.println("You have successfully subscribed to the monthly plan");
                case "4" -> { return; }
                default -> System.out.println("Invalid Choice, try again.");
            }
        }
    }
}