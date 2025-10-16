import java.time.LocalDate;
import java.util.*;

class Transaction {
    LocalDate date;
    String type;
    double amount;

    Transaction(String type, double amount) {
        this.date = LocalDate.now();
        this.type = type;
        this.amount = amount;
    }

    void display() {
        System.out.println(date + " | " + type + " | ₹" + amount);
    }
}

class Account {
    private static int counter = 1001;
    private int accNo;
    private String holderName;
    private double balance;
    private String type;
    private List<Transaction> transactions = new ArrayList<>();

    Account(String type, String holderName, double initialDeposit) {
        this.accNo = counter++;
        this.type = type;
        this.holderName = holderName;
        this.balance = initialDeposit;
        transactions.add(new Transaction("Initial Deposit", initialDeposit));
        System.out.println("Account created successfully! Account No: " + accNo);
    }

    int getAccNo() {
        return accNo;
    }

    double getBalance() {
        return balance;
    }

    void deposit(double amount) {
        balance += amount;
        transactions.add(new Transaction("Deposit", amount));
        System.out.println("₹" + amount + " deposited successfully.");
    }

    void withdraw(double amount) {
        double limit = 10000;
        if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else if (amount > limit) {
            System.out.println("Withdrawal exceeds daily limit of ₹10,000!");
        } else {
            balance -= amount;
            transactions.add(new Transaction("Withdrawal", amount));
            System.out.println("₹" + amount + " withdrawn successfully.");
        }
    }

    void displayInfo() {
        System.out.println("--- Account Information ---");
        System.out.println("Account No: " + accNo);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Account Type: " + type);
        System.out.println("Balance: ₹" + balance);
    }

    void printPassbook(LocalDate from, LocalDate to) {
        System.out.println("--- Passbook for Account No: " + accNo + " ---");
        for (Transaction t : transactions) {
            if ((from == null || !t.date.isBefore(from)) && (to == null || !t.date.isAfter(to))) {
                t.display();
            }
        }
    }
}

class Bank {
    private String name;
    private Map<Integer, Account> accounts = new HashMap<>();

    Bank(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }

    void createAccount(String type, String name, double deposit) {
        Account acc = new Account(type, name, deposit);
        accounts.put(acc.getAccNo(), acc);
    }

    Account getAccount(int accNo) {
        return accounts.get(accNo);
    }
}

public class BankingApp {
    public static void main(String[] args) {
        Bank bank = new Bank("OOP Bank");
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== " + bank.getName() + " =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Display Account Information");
            System.out.println("6. Print Passbook");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Account Type (savings/current): ");
                    String type = sc.next();
                    System.out.print("Enter Holder Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();
                    System.out.print("Enter Initial Deposit: ");
                    double deposit = sc.nextDouble();
                    bank.createAccount(type, name, deposit);
                }
                case 2 -> {
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    Account acc = bank.getAccount(accNo);
                    if (acc != null) {
                        System.out.print("Enter Amount to Deposit: ");
                        double amt = sc.nextDouble();
                        acc.deposit(amt);
                    } else System.out.println("Account not found!");
                }
                case 3 -> {
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    Account acc = bank.getAccount(accNo);
                    if (acc != null) {
                        System.out.print("Enter Amount to Withdraw: ");
                        double amt = sc.nextDouble();
                        acc.withdraw(amt);
                    } else System.out.println("Account not found!");
                }
                case 4 -> {
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    Account acc = bank.getAccount(accNo);
                    if (acc != null) System.out.println("Balance: ₹" + acc.getBalance());
                    else System.out.println("Account not found!");
                }
                case 5 -> {
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    Account acc = bank.getAccount(accNo);
                    if (acc != null) acc.displayInfo();
                    else System.out.println("Account not found!");
                }
                case 6 -> {
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    Account acc = bank.getAccount(accNo);
                    if (acc != null) acc.printPassbook(null, null);
                    else System.out.println("Account not found!");
                }
                case 7 -> {
                    System.out.println("Thank you for banking with us!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid option! Try again.");
            }
        }
    }
}
