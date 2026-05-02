/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exe7; // Muhammad Ali 73051
import java.util.Scanner;
public class Exe7 {
    public static void main(String[] args) {
     Scanner s=new Scanner(System.in); // Muhammad Ali 73051
     System.out.println("Entyer radius");
     double r=s.nextDouble();
     System.out.println("Entyer height"); // Muhammad Ali 73051
     double h=s.nextDouble();
     Circle ci=new Circle(); // Muhammad Ali 73051
     ci.draw();
     Cylinder c=new Cylinder();
     double result=c.calculateArea(r,h); // Muhammad Ali 73051
     System.out.println("Area of cylinder is "+result);  
    }  
}
