/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exe8; //Muhammad Ali 73051
import java.util.Scanner;
abstract class BankAccount {
    String accountHolder;
    int accountNumber; //Muhammad Ali 73051
    double balance;
    void setData(String name, int accNo, double bal) {
        accountHolder = name; //Muhammad Ali 73051
        accountNumber = accNo;
        balance = bal;
    } //Muhammad Ali 73051
    abstract void deposit(double amount);
    abstract void withdraw(double amount);
    void displayInfo() { //Muhammad Ali 73051
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println();
    } //Muhammad Ali 73051
}

