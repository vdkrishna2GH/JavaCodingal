import java.util.Scanner;

public class LoopSum {
    public static void main(String[] args) {
        int limit, sum=0;
        Scanner scn=new Scanner(System.in);
        System.out.println("Enter number limit:");
        limit = scn.nextInt();
        for(int i=0;i<limit;i++){
            sum +=i;
        }
        System.out.println("Sum of "+ limit + " natural numbers is "+ sum);
    }
}
