/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assigment1;

/**
 *
 * @author hp
 */
public class account {private final int ID;       
    private double balance;     

    
    private static int idCounter = 1000;

    
    public account(double initialBalance) {
        this.ID = idCounter++;  
        if (initialBalance > 0.0) {
            this.balance = initialBalance;
        } else {
            this.balance = 0.0;
        }
    }

    
    public String get() {
        return "Account ID: " + ID + ", Balance: $" + balance;
    }

    
    public void setDeposit(double Depamount) {
        if (Depamount > 0) {
            balance += Depamount;
            System.out.println("Deposited $" + Depamount + " to account " + ID);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    
    public void setDebit(double amount) {
        if (amount > balance) {
            System.out.println("Debit amount exceeded account balance.");
        } else if (amount <= 0) {
            System.out.println("Debit amount must be positive.");
        } else {
            balance -= amount;
            System.out.println("Debited $" + amount + " from account " + ID);
        }
    }
    
}
