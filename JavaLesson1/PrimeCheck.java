import java.util.Scanner;
public class PrimeCheck {
    public static void main(String[] args) {
        int number, limit;
        Scanner scn= new Scanner(System.in);
        System.out.println("Enter the number limit:");
        limit =scn.nextInt();
        
        for(int i=0;i<limit;i++){
            System.out.println("Enter a number for prime-check:");
            number =scn.nextInt();
            int count = 0;
            for(int div=2;(div * div) <= number;div++){
                if((number % div) == 0){
                    count ++;
                   // System.out.println(number + "is not prime.");
                    break;
                }
                
            }
            if( count ==0)
              System.out.println(number + "is prime.");
            else
                System.out.println(number + "is not prime.");      
            
        }

    }
}
