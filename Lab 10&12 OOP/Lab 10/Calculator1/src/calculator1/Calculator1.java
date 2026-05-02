/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculator1; // Muhammad Ali 73051
import java.util.Scanner;
public class Calculator1 {
int sum(int a,int b,int c){
        return a+b+c; // Muhammad Ali 73051
}
int sum(int a, int b){
    return a+b;
}
int subtract(int a, int b, int c){ // Muhammad Ali 73051
    return a-b-c;
}
int subtract(int a, int b){
    return a-b; // Muhammad Ali 73051
}
int product(int a, int b, int c){
    return a*b*c;
} // Muhammad Ali 73051
int product(int a, int b){
    return a*b;
}
int division(int a, int b){ // Muhammad Ali 73051
    return a/b;
}
int division(int a, int b, int c){
    return (a/b)/c;
}
    public static void main(String[] args) { // Muhammad Ali 73051
       int a,b,c;
       Calculator1 ca = new Calculator1();
       Scanner s=new Scanner(System.in);
       System.out.println("Enter values:");
       a=s.nextInt(); // Muhammad Ali 73051
       b=s.nextInt();
       c=s.nextInt();
       int result=ca.sum(a,b); // Muhammad Ali 73051
       System.out.println("The sum of "+a+" and "+b+" is " +result);
       result=ca.sum(a,b,c);
       System.out.println("Sum of "+a+" "+b+" "+c+" is " +result);
       result=ca.subtract(a,b);
       System.out.println("The subtraction of "+a+" and "+b+" is "+result);
       result=ca.subtract(a, b,c); // Muhammad Ali 73051
       System.out.println("Subtraction of "+a+" "+b+" "+c+" is "+result);
       result=ca.product(a, b); 
       System.out.println("The product of "+a+" and "+b+" is "+result);
       result=ca.product(a,b,c); // Muhammad Ali 73051
       System.out.println("Product of "+a+" "+b+" "+c+" is "+result);
       result=ca.division(a,b);
       System.out.println("The division of "+a+" and "+b+" is "+result);
       result=ca.division(a,b,c); // Muhammad Ali 73051
       System.out.println("Division of "+a+" "+b+" "+c+" is "+result);
    }
}
