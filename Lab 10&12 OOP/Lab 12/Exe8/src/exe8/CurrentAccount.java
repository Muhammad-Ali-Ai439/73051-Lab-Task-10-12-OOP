/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exe8; //Muhammad Ali 73051
class CurrentAccount extends BankAccount {
    double overdraftLimit = 1000; 
    void deposit(double amount) {
        balance += amount; //Muhammad Ali 73051
        System.out.println("Deposited in Current: " + amount);
    } //Muhammad Ali 73051
    void withdraw(double amount) {
        if (balance + overdraftLimit >= amount) {
            balance -= amount; //Muhammad Ali 73051
            System.out.println("Withdrawn from Current: " + amount);
        } else { //Muhammad Ali 73051
            System.out.println("Withdrawal exceeds overdraft limit!");
        }
    } //Muhammad Ali 73051
}
