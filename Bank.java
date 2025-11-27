import java.util.*;

class BankAccount {
    private String name;
    private String accountNumber;
    private double balance;

    public BankAccount(String name, String accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited: " + amount);
        } else {
            System.out.println("Invalid amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("Amount withdrawn: " + amount);
        }
    }

    public void showDetails() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Name: " + name);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

    public double getBalance() {
        return balance;
    }
}

public class Bank {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<BankAccount> accounts = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== BANK ACCOUNT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. View Account Details");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1: createAccount(); break;
                case 2: depositMoney(); break;
                case 3: withdrawMoney(); break;
                case 4: checkBalance(); break;
                case 5: viewDetails(); break;
                case 6: System.exit(0);
                default: System.out.println("Invalid choice!");
            }
        }
    }

    public static void createAccount() {
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Account Number: ");
        String accNo = scanner.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = scanner.nextDouble();

        accounts.add(new BankAccount(name, accNo, balance));
        System.out.println("Account Created Successfully!");
    }

    public static BankAccount findAccount(String accNo) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(accNo)) {
                return acc;
            }
        }
        return null;
    }

    public static void depositMoney() {
        System.out.print("Enter Account Number: ");
        String accNo = scanner.nextLine();

        BankAccount acc = findAccount(accNo);
        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter Amount to Deposit: ");
        double amount = scanner.nextDouble();
        acc.deposit(amount);
    }

    public static void withdrawMoney() {
        System.out.print("Enter Account Number: ");
        String accNo = scanner.nextLine();

        BankAccount acc = findAccount(accNo);
        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter Amount to Withdraw: ");
        double amount = scanner.nextDouble();
        acc.withdraw(amount);
    }

    public static void checkBalance() {
        System.out.print("Enter Account Number: ");
        String accNo = scanner.nextLine();

        BankAccount acc = findAccount(accNo);
        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.println("Current Balance: " + acc.getBalance());
    }

    public static void viewDetails() {
        System.out.print("Enter Account Number: ");
        String accNo = scanner.nextLine();

        BankAccount acc = findAccount(accNo);
        if (acc == null) {
            System.out.println("Account not found!");
            return;
        }

        acc.showDetails();
    }
}
