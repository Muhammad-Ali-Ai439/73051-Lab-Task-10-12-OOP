/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exe8; //Muhammad Ali 73051
public class Exe8 {
    public static void main(String[] args) {   
        SavingsAccount s1 = new SavingsAccount();
        CurrentAccount c1 = new CurrentAccount(); //Muhammad Ali 73051

        s1.setData("Ali", 201, 2000); //Muhammad Ali 73051
        c1.setData("Ahmed", 202, 1000);
        s1.deposit(500);
        s1.withdraw(1800);
        s1.displayInfo(); //Muhammad Ali 73051
        c1.deposit(1000);
        c1.withdraw(2500);
        c1.displayInfo(); //Muhammad Ali 73051
    }
}