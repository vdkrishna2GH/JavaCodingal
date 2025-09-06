import java.util.Scanner;
public class PrimeRange {
    public static void main(String[] args) {
        Scanner scn= new Scanner(System.in);
        System.out.println("Enter lowvalue for the range:");
        int lowvalue = scn.nextInt();
        System.out.println("Enter highvalue for the range:");
        int highvalue = scn.nextInt();
        System.out.println("Prime numbers between "+lowvalue+"and "+ highvalue+"are: ");
        for(int i=lowvalue;i<= highvalue;i++){
            int cnt=0;
            for(int j=2;(j*j)<=i;j++){
                if(i%j == 0){
                    cnt++;
                    break;
                }
            }
            if(cnt==0)
               System.out.println(i);
        }
    }
}
