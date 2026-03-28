abstract class BankAccount {
    double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    abstract void deposit(double amount);
    abstract void withdraw(double amount);

    double getBalance() {
        return balance;
    }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(double balance) {
        super(balance);
    }

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) {
        if (amount <= balance)
            balance -= amount;
        else
            System.out.println("Insufficient funds in Savings Account");
    }
}

class CheckingAccount extends BankAccount {
    double overdraftLimit = 500;

    CheckingAccount(double balance) {
        super(balance);
    }

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) {
        if (amount <= balance + overdraftLimit)
            balance -= amount;
        else
            System.out.println("Overdraft limit exceeded");
    }
}

public class Inheritance3 {
    public static void main(String[] args) {
        BankAccount acc1 = new SavingsAccount(1000);
        BankAccount acc2 = new CheckingAccount(1000);

        acc1.withdraw(1200);
        acc2.withdraw(1300);

        System.out.println("Savings Balance: " + acc1.getBalance());
        System.out.println("Checking Balance: " + acc2.getBalance());
    }
}
