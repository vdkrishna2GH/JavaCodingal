import java.util.Scanner;
public class swap {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int a,b;
        System.out.println("Enter numbers to be swapped: ");
        a = scn.nextInt();
        b = scn.nextInt();
        System.out.println("Before Swap:"+"Number1= "+ a +"  Number2="+b);
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After Swap:" + "Number1=" + a + "  Number2=" + b);
    }
}
