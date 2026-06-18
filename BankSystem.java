import java.util.HashMap;
import java.util.Scanner;

class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public double getBalance() { return balance; }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited ₹" + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Successfully withdrew ₹" + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }
}

public class BankSystem {
    public static void main(String[] args) {
        HashMap<String, BankAccount> accountMap = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        
        // Seed default data
        accountMap.put("1001", new BankAccount("1001", "Amit Kumar", 5000.0));
        accountMap.put("1002", new BankAccount("1002", "Rohan Sharma", 3000.0));

        System.out.println("--- Welcome to High-Performance Bank System (HashMap) ---");
        
        while (true) {
            System.out.println("\n=================================");
            System.out.println("1. Create New Account");
            System.out.println("2. Check Balance");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Transfer Money");
            System.out.println("6. Exit");
            System.out.print("Enter your choice (1-6): ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            if (choice == 6) {
                System.out.println("Thank you for using our system!");
                break;
            }
            
            switch (choice) {
                case 1: // CREATE ACCOUNT
                    System.out.print("Enter a unique Account Number: ");
                    String newAccNum = scanner.nextLine();
                    
                    if (accountMap.containsKey(newAccNum)) {
                        System.out.println("Error: Account number already exists!");
                    } else {
                        System.out.print("Enter Account Holder Name: ");
                        String newName = scanner.nextLine();
                        System.out.print("Enter Initial Deposit Amount: ₹");
                        double initialDeposit = scanner.nextDouble();
                        
                        accountMap.put(newAccNum, new BankAccount(newAccNum, newName, initialDeposit));
                        System.out.println("Account created successfully for " + newName + "!");
                    }
                    break;
                    
                case 2: // CHECK BALANCE
                    System.out.print("Enter Account Number: ");
                    String searchId = scanner.nextLine();
                    BankAccount foundAcc = accountMap.get(searchId);
                    
                    if (foundAcc != null) {
                        System.out.println("Account Holder: " + foundAcc.getAccountHolder());
                        System.out.println("Current Balance: ₹" + foundAcc.getBalance());
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;
                    
                case 3: // DEPOSIT
                    System.out.print("Enter Account Number: ");
                    searchId = scanner.nextLine();
                    foundAcc = accountMap.get(searchId);
                    
                    if (foundAcc != null) {
                        System.out.print("Enter amount to deposit: ₹");
                        double dAmount = scanner.nextDouble();
                        foundAcc.deposit(dAmount);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;
                    
                case 4: // WITHDRAW
                    System.out.print("Enter Account Number: ");
                    searchId = scanner.nextLine();
                    foundAcc = accountMap.get(searchId);
                    
                    if (foundAcc != null) {
                        System.out.print("Enter amount to withdraw: ₹");
                        double wAmount = scanner.nextDouble();
                        foundAcc.withdraw(wAmount);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 5: // TRANSFER MONEY (WITH SELF-TRANSFER BLOCKING)
                    System.out.print("Enter YOUR Account Number (Sender): ");
                    String senderId = scanner.nextLine();
                    BankAccount senderAcc = accountMap.get(senderId);

                    if (senderAcc == null) {
                        System.out.println("Sender account not found!");
                        break;
                    }

                    System.out.print("Enter TARGET Account Number (Receiver): ");
                    String receiverId = scanner.nextLine();

                    // CRUCIAL VALIDATION: String equality check using .equals()
                    if (senderId.equals(receiverId)) {
                        System.out.println("Transaction Denied: Sender and Receiver account numbers cannot be the same!");
                        break; // Terminates the case execution early
                    }

                    BankAccount receiverAcc = accountMap.get(receiverId);
                    if (receiverAcc == null) {
                        System.out.println("Receiver account not found!");
                        break;
                    }

                    System.out.print("Enter Amount to Transfer: ₹");
                    double transferAmount = scanner.nextDouble();

                    if (transferAmount > 0 && senderAcc.getBalance() >= transferAmount) {
                        senderAcc.withdraw(transferAmount);
                        receiverAcc.deposit(transferAmount);
                        System.out.println("Transfer successful! Sent ₹" + transferAmount + " to " + receiverAcc.getAccountHolder());
                    } else {
                        System.out.println("Transfer failed! Insufficient balance or invalid amount.");
                    }
                    break;
                    
                default:
                    System.out.println("Invalid Choice!");
            }
        }
        scanner.close();
    }
}
