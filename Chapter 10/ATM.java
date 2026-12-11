/*
Author: Whittaker Yuen
Date: 12/11/2026

This program simulates an ATM machine.
10 accounts are created (0-9) with a default balance of $100 each.
It allows users to select an account, check balance, and withdraw and deposit money,
and returns to the ID prompt after exiting the main menu.
*/
import java.util.Date;
import java.util.Scanner;
public class ATM {
    //Main method
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Account[] accounts = new Account[10]; // Initialize an array to store 10 accounts
        for (int i = 0; i < accounts.length; i++) {
            accounts[i] = new Account(i, 100); // Initialize each account with an ID and a default balance of 100
        }

        // ATM simulation loop. The system never stops, this loop will run continuously.
        while (true) {
            // Ask the user to enter an ID until a valid one is entered.
            System.out.print("Enter an account ID: ");
            int id = input.nextInt();
            while (id < 0 || id >= accounts.length) {
                System.out.println("Invalid account ID. Please try again.");
                id = input.nextInt();
            }

            Account account = accounts[id];

            // Main menu. Repeats until user enters 4 to exit.
            int choice = 0;
            while (choice != 4) {
                System.out.println("Main menu:");
                System.out.println("1: Check balance");
                System.out.println("2: Withdraw");
                System.out.println("3: Deposit");
                System.out.println("4: Exit");
                System.out.print("Enter your choice: ");
                choice = input.nextInt();

                switch (choice) {
                    case 1:
                        System.out.println("The balance is: " + account.getBalance());
                        break;
                    case 2:
                        System.out.print("Enter the amount to withdraw: ");
                        double amount = input.nextDouble();
                        account.withdraw(amount);
                        break;
                    case 3:
                        System.out.print("Enter the amount to deposit: ");
                        double depositAmount = input.nextDouble();
                        account.deposit(depositAmount);
                        break;
                    case 4:
                        System.out.println("Exiting the main menu.");
                        System.out.println("");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 4.");
                    }

                }
            }
        }
    }
    

/** Define the Account class */
class Account {
    private int id = 0;
    private double balance = 0;
    private static double annualInterestRate = 0;
    private Date dateCreated;

    /** Default constructor that initializes the dateCreated field */
    public Account() {
        dateCreated = new Date();
    }

    /** Constructor that initializes the account with a specific ID and balance */
    public Account(int newId, double newBalance) {
        id = newId;
        balance = newBalance;
        dateCreated = new Date();
    }

    /** Returns the ID of the account */
    public int getId() {
        return id;
    }

    /** Sets the ID of the account */
    public void setId(int newId) {
        id = newId;
    }

    /** Returns the balance of the account */
    public double getBalance() {
        return balance;
    }

    /** Sets the balance of the account */
    public void setBalance(double newBalance) {
        balance = newBalance;
    }

    /** Returns the annual interest rate of the account */
    public double getAnnualInterestRate() {
        return annualInterestRate;
    }

    /** Sets the annual interest rate of the account */
    public void setAnnualInterestRate(double newAnnualInterestRate) {
        annualInterestRate = newAnnualInterestRate;
    }

    /** Returns the date the account was created */
    public Date getDateCreated() {
        return dateCreated;
    }

    /** Returns the monthly interest rate of the account */
    public double getMonthlyInterestRate() {
        return annualInterestRate / 12;
    }

    /** Returns the monthly interest of the account */
    public double getMonthlyInterest() {
        return balance * (getMonthlyInterestRate() / 100);
    }

    /** Withdraws a specified amount from the account */
    public void withdraw(double amount) {
        balance -= amount;
    }

    /** Deposits a specified amount into the account */
    public void deposit(double amount) {
        balance += amount;
    }
}