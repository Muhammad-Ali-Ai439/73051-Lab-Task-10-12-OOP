/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exe9; //Muhammad Ali 73051
public class Exe9 {
    public static void main(String[] args) {
        Manager m = new Manager();
        m.setData("Ali", 101, 10000); //Muhammad Ali 73051
        m.calculateSalary();
        m.displayInfo(); //Muhammad Ali 73051
        System.out.println();
        Programmer p = new Programmer();
        p.setData("Ahmed", 102, 40, 500);
        p.calculateSalary(); //Muhammad Ali 73051
        p.displayInfo();
    } //Muhammad Ali 73051
}
