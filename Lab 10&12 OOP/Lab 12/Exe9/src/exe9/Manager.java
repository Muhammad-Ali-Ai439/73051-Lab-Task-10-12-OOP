/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exe9; //Muhammad Ali 73051
class Manager extends Employee {
    double bonus; //Muhammad Ali 73051
    void setData(String n, int i, double b) {
        name = n;
        id = i;
        bonus = b; //Muhammad Ali 73051
    } 
    void calculateSalary() {
        salary = 50000 + bonus;  
    } 
    void displayInfo() { //Muhammad Ali 73051
        System.out.println("Manager Info:");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id); //Muhammad Ali 73051
        System.out.println("Salary: " + salary);
    } //Muhammad Ali 73051
}
