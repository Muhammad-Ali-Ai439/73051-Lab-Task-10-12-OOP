/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exe8; //Muhammad Ali 73051
class SavingsAccount extends BankAccount {
    double minBalance = 500;
    void deposit(double amount) { //Muhammad Ali 73051
        balance += amount;
        System.out.println("Deposited in Savings: " + amount);
    } //Muhammad Ali 73051
    void withdraw(double amount) {
        if (balance - amount >= minBalance) {
            balance -= amount; //Muhammad Ali 73051
            System.out.println("Withdrawn from Savings: " + amount);
        } 
        else { //Muhammad Ali 73051
            System.out.println("Cannot withdraw! Minimum balance must be maintained.");
        }
    }
}
