import java.util.Scanner;

public class PickaDay {
    public static void main(String[] args) {
        Scanner scn=new Scanner(System.in);
        System.out.println("Enter a number (1-7)");
        int day=scn.nextInt();
        switch(day){
            case 1: 
                System.out.println("Its a Sunday.");break;
            case 2: 
                System.out.println("Its a Monday.");break;
            case 3: 
                System.out.println("Its a Tuesday.");break;    
            case 4:
                System.out.println("Its a Wednesday."); break;
            case 5: 
                System.out.println("Its a Thursday.");  break;
            case 6:
                System.out.println("Its a Friday. ");   break;
            case 7:     
                System.out.println("Its a Saturday.");       
        }
    }
    
}
