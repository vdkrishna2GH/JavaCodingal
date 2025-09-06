import java.util.Scanner;
public class HelloUser {
    public static void main(String[] args) {
        System.out.println("========Getting User Input============");
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter a string, integer and decimal number :");
        String str = scn.nextLine();
        System.out.println("String entered: "+ str);
        int num= scn.nextInt();
        System.out.println("Number entered: "+ num);
        float flt=scn.nextFloat();
        System.out.println("Float number entered: "+flt);
    }
}
