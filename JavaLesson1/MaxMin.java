import java.util.Scanner;

public class MaxMin {
    public static void main(String[] args) {
        int number;char choice;
        int max= Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        Scanner scn = new Scanner(System.in);
        do{
            System.out.println("Enter a number:");
            number = scn.nextInt();
            if(number > max){
                max = number;
            }
            if(number < min){
                min = number;
            }
            System.out.println("Continue? Y/N");
            choice = scn.next().charAt(0);
        }while(choice == 'Y' || choice == 'y');
        System.out.println("Largest number:"+max);
        System.out.println("Smallest number:"+min);
    }
}
