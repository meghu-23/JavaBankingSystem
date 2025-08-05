package bankingSystem;
import java.util.*;

class BankAccount {
    private String accountNo;
    private String password;
    private double balance;
    private List<String> transactions = new ArrayList<>();
    protected Scanner scanner = new Scanner(System.in);

   
    public BankAccount(String accountNo, String password, double initialBalance) {
        this.accountNo = accountNo;
        this.password = password;
        this.balance = initialBalance;
    }

    
    public String getAccountNo() { return accountNo; }
    public void setAccountNo(String accountNo) { this.accountNo = accountNo; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public List<String> getTransactions() { return transactions; }

    
    public boolean login(String acc, String pass) {
        return acc.equals(accountNo) && pass.equals(password);
    }

  
    public void deposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = scanner.nextDouble();
        if (amount > 0) {
            balance += amount;
            transactions.add("Deposited: ₹" + amount);
            System.out.println("Amount deposited successfully.");
        } else {
            System.out.println("Invalid amount.");
        }
    }

    
    public void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactions.add("Withdrawn: ₹" + amount);
            System.out.println("Amount withdrawn successfully.");
        } else {
            System.out.println("Invalid or insufficient balance.");
        }
    }


    public void transfer() {
        System.out.print("Enter amount to transfer: ");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // consume newline

        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return;
        }

        int otp = new Random().nextInt(9000) + 1000;
        System.out.println("Generated OTP: " + otp);

        System.out.print("Enter OTP: ");
        int enteredOtp = scanner.nextInt();

        if (enteredOtp == otp) {
            balance -= amount;
            transactions.add("Transferred: ₹" + amount);
            System.out.println("Transfer successful.");
        } else {
            System.out.println("Invalid OTP. Transfer cancelled.");
        }
    }

    // Logout
    public void logout() {
        System.out.println("\nLogging out...");
        System.out.println("Transaction History:");
        for (String log : transactions) {
            System.out.println(log);
        }
        System.out.printf("Remaining Balance: ₹%.2f\n", balance);
    }
}
