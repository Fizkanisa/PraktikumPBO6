/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Inheritance;

/**
 *
 * @author zettopiaa
 */
class Account {
    String accNo;
    double balance;

    Account(String accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }

    void showInfo() {
        System.out.println("Account: " + accNo + ", Balance: " + balance);
    }
}

class SavingsAccount extends Account {
    double interestRate;

    SavingsAccount(String accNo, double balance, double interestRate) {
        super(accNo, balance);
        this.interestRate = interestRate;
    }

    void addInterest() {
        balance += balance * interestRate;
        System.out.println(accNo + " got interest, new balance: " + balance);
    }
}

class CheckingAccount extends Account {
    double overdraftLimit;

    CheckingAccount(String accNo, double balance, double overdraftLimit) {
        super(accNo, balance);
        this.overdraftLimit = overdraftLimit;
    }
}

public class Bank {
    public static void main(String[] args) {
        // Membuat array Account berisi berbagai tipe akun
        Account[] accounts = {
            new SavingsAccount("SA001", 1000, 0.05),
            new CheckingAccount("CA001", 500, 200),
            new SavingsAccount("SA002", 2000, 0.03)
        };

        // Iterasi setiap akun
        for (Account acc : accounts) {
            acc.showInfo();

            // Jika akun adalah SavingsAccount, tambahkan bunga
            if (acc instanceof SavingsAccount) {
                SavingsAccount sa = (SavingsAccount) acc;
                sa.addInterest();
            }
        }
    }
}
