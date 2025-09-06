import java.util.Scanner;
public class Grading {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        System.out.println("Enter your marks:  ");
        int marks= scn.nextInt();
        if (marks > 90 ){
            System.out.println("Your grade is O ");
        }    
        else if(marks > 80 && marks <= 90){
            System.out.println("Your grade is A+ .");
        }    
        else if(marks > 70 && marks <= 80 ){
             System.out.println("Your grade is A. ");
        }     
        else if (marks >60 && marks <= 70){
            System.out.println("Your grade is B.");
        }
        else{
            System.out.println("Your grade is C.");
        }    
        
    }
}
