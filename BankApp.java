import java.util.Scanner;
public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Bank Account Simulation ===");

        System.out.print("Enter account holder name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter account number: ");
        String accNo = sc.nextLine().trim();

        Account account = new Account(accNo, name, 0.0);

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Choice: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1": // Deposit
                    System.out.print("Enter deposit amount: ");
                    String dep = sc.nextLine().trim();
                    try {
                        double amt = Double.parseDouble(dep);
                        account.deposit(amt);
                        System.out.printf("Deposited %.2f successfully. New balance: %.2f%n", amt, account.getBalance());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number format.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case "2": // Withdraw
                    System.out.print("Enter withdrawal amount: ");
                    String w = sc.nextLine().trim();
                    try {
                        double amt = Double.parseDouble(w);
                        boolean ok = account.withdraw(amt);
                        if (ok) {
                            System.out.printf("Withdrew %.2f successfully. New balance: %.2f%n", amt, account.getBalance());
                        } else {
                            System.out.println("Insufficient funds.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number format.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case "3": // Balance
                    System.out.printf("Current balance: %.2f%n", account.getBalance());
                    break;

                case "4": // History
                    System.out.println("\nTransaction history:");
                    account.printHistory();
                    System.out.println();
                    break;

                case "5": // Exit
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter 1-5.");
            }
        }

        sc.close();
    }

    private static void printMenu() {
        System.out.println("\nMenu:");
        System.out.println("1) Deposit");
        System.out.println("2) Withdraw");
        System.out.println("3) Show Balance");
        System.out.println("4) Transaction History");
        System.out.println("5) Exit");
    }
}
