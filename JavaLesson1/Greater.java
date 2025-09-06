import java.util.Scanner;
public class Greater {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = scn.nextInt();
        if (num > 10){
            System.out.println("I am greater than 10.");
        }else{
            System.out.println("Sorry I feel bad.");
        }
    }
}
