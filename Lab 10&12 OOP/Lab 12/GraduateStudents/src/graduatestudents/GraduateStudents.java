/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package graduatestudents;  //Muhammad Ali 73051
import java.util.Scanner;
public class GraduateStudents extends Students {
   void grade(int a, int b){ //Muhammad Ali 73051
       int p=(a/b)*100;
       if(p>80||p<=100)
           System.out.println("Grade A");
       else if(p>60||p<=80) //Muhammad Ali 73051
           System.out.println("Grade B");  
       else if(p>40||p<=60)
           System.out.println("Grade C");        
       else //Muhammad Ali 73051
           System.out.println("Grade F");
   }
    public static void main(String[] args) {
        int a,b; //Muhammad Ali 73051
        Scanner k=new Scanner(System.in);
        System.out.println("Enter marks of subject");
        a=k.nextInt();
        System.out.println("Enter total marks of subject");
        b=k.nextInt(); //Muhammad Ali 73051
       Students s= new GraduateStudents();
       s.grade(a,b);
       s.show();
    } //Muhammad Ali 73051
}

