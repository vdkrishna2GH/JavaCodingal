import java.lang.*;
import java.io.*;
import java.util.Scanner;
public class Circle {
   public static void main(String args[]){
    double radius,area;
    Scanner scn = new Scanner(System.in);
    System.out.println("Enter the radius:");
    radius = scn.nextDouble();
    area = Math.PI * Math.pow(radius,2);
    System.out.printf("Area of circle = %.2f", area);
   }
    
    
}
