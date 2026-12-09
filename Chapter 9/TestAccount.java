/*
Author: Whittaker Yuen
Date 12/8/2026
 
This program creates an Account class that has a constructor to create an account with a specified id and initial balance.
It also has methods to get and set the id, balance, and annual interest rate, as well as methods to get the monthly interest rate and monthly interest.
The class also has methods to withdraw and deposit money from the account.
*/
import java.util.Date;

public class TestAccount {
    public static void main(String[] args) {
        Account account = new Account(1122, 20000);
        account.setAnnualInterestRate(4.5);

        System.out.println("Account ID: " + account.getId());
        System.out.println("Date Created: " + account.getDateCreated());
        System.out.println("Balance: $" + account.getBalance());

        account.withdraw(2500);
        System.out.println("Balance after $2500 withdrawal: $" + account.getBalance());

        account.deposit(3000);
        System.out.println("Balance after $3000 deposit: $" + account.getBalance());

        System.out.println("Monthly Interest: $" + account.getMonthlyInterest());
    }
}

class Account {
    private int id = 0;
    private double balance = 0;
    private static double annualInterestRate = 0;
    private Date dateCreated;

    public Account() {
        dateCreated = new Date();
    }

    public Account(int newId, double newBalance) {
        id = newId;
        balance = newBalance;
        dateCreated = new Date();
    }

    public int getId() {
        return id;
    }

    public void setId(int newId) {
        id = newId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double newBalance) {
        balance = newBalance;
    }

    public double getAnnualInterestRate() {
        return annualInterestRate;
    }

    public void setAnnualInterestRate(double newAnnualInterestRate) {
        annualInterestRate = newAnnualInterestRate;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    public double getMonthlyInterestRate() {
        return annualInterestRate / 12;
    }

    public double getMonthlyInterest() {
        return balance * (getMonthlyInterestRate() / 100);
    }

    public void withdraw(double amount) {
        balance -= amount;
    }

    public void deposit(double amount) {
        balance += amount;
    }
}
