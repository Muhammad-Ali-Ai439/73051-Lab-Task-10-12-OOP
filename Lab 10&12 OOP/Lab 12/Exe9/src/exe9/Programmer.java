/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exe9; //Muhammad Ali 73051
class Programmer extends Employee {
    int hoursWorked;
    double hourlyRate; //Muhammad Ali 73051
    void setData(String n, int i, int h, double rate) {
        name = n;
        id = i;
        hoursWorked = h; //Muhammad Ali 73051
        hourlyRate = rate;
    }
    void calculateSalary() {
        salary = hoursWorked * hourlyRate;
    } //Muhammad Ali 73051
    void displayInfo() {
        System.out.println("Programmer Info:");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id); //Muhammad Ali 73051
        System.out.println("Salary: " + salary);
    }
} //Muhammad Ali 73051
