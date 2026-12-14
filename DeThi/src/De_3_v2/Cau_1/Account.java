package De_3_v2.Cau_1;

import java.text.NumberFormat;
import java.util.Locale;

public class Account {
    @Override
    public String toString() {
        NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.US);

        return "Account [accountNumber=" + accountNumber
                + ", name=" + name
                + ", balance=" + nf.format(balance) + "]";
    }

    public Account() {
        accountNumber = 999999;
        name = "chưa xác định";
        balance = 50000;
    }

    public Account(long accountNumber, String name) {
        this(accountNumber, name, 50000);
    }

    public Account(long accountNumber, String name, double balance) {
        this.accountNumber = accountNumber > 0 ? accountNumber : 999999;
        this.name = name != null && !name.trim().isEmpty()
                ? name
                : "chưa xác định";
        this.balance = balance >= 50000 ? balance : 50000;
    }

    private long accountNumber;
    private String name;
    private double balance;
    private final double RATE = 0.035;

    public long getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public Boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }

    public Boolean withdraw(double amount, double fee) {
        if (amount > 0 && fee >= 0 && amount + fee <= balance) {
            balance -= amount + fee;
            return true;
        }
        return false;
    }

    public void addInterest() {
        balance += balance * RATE;
        System.out.println("balance + balance * RATE = " + balance);
    }

    public Boolean transfer(Account acc2, double amount) {
        if (acc2 != null && acc2 != this && amount > 0 && amount <= balance) {
            balance -= amount;
            acc2.balance += amount;
            return true;
        }
        return false;
    }

}
