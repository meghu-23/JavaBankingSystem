package bankingSystem;
import java.util.*;
public class BankingApp {
    private static Scanner scanner = new Scanner(System.in);
    private static List<BankAccount> accounts = new ArrayList<>();

    public static void main(String[] args) {
        
        accounts.add(new BankAccount("1001", "pass1", 5000.00));
        accounts.add(new BankAccount("1002", "pass2", 3000.00));
        accounts.add(new PremiumBankAccount("2001", "premium", 10000.00));

        System.out.println("=== Welcome to Indian Bank ===");

        BankAccount currentUser = loginUser();
        if (currentUser == null) {
            System.out.println("Invalid credentials. Exiting...");
            return;
        }

        boolean exit = false;
        while (!exit) {
            System.out.println("\nChoose an option:");
            System.out.println("1) Deposit");
            System.out.println("2) Withdraw");
            System.out.println("3) Transfer");
            System.out.println("4) Logout");

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    currentUser.deposit();
                    break;
                case 2:
                    currentUser.withdraw();
                    break;
                case 3:
                    currentUser.transfer();
                    break;
                case 4:
                    currentUser.logout();
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static BankAccount loginUser() {
        System.out.print("Enter Bank Account No: ");
        String inputAcc = scanner.nextLine();

        System.out.print("Enter Password: ");
        String inputPass = scanner.nextLine();

        for (BankAccount acc : accounts) {
            if (acc.login(inputAcc, inputPass)) {
                System.out.println("Login successful. Welcome!");
                return acc;
            }
        }
        return null;
    }
}
