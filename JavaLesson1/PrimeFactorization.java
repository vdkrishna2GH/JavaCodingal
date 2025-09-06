import java.util.Scanner;

public class PrimeFactorization {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        int number;
        System.out.println("Enter the number to be factorized:");
        number = scn.nextInt();
        System.out.println("Prime factors of "+ number );
        for(int factor=2;(factor*factor) <=number;factor++){
            if(number % factor == 0){
                number/=factor;
                System.out.println(factor+" ");
            }
        }
        if(number !=1)
           System.out.println(number);
    }
}
