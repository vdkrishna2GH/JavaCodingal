public class Calci {
    public static void main(String[] args) {
        int a =10 , b=5; 
        int sum = a+b;
        int diff = a-b;
        int mult = a*b;
        int div = a/b;
        String magic = "+++++++++Magic++++++++++++++";
        System.out.println("-----Method-1----------");
        System.out.println("Addition of a & b:"+ sum);
        System.out.println("Difference of a & b:"+ diff);
        System.out.println("Product of a & b:"+ mult);
        System.out.println("Division of a by b:" + div);
        System.out.println("----------Method-2--------");
        System.out.println("Addition of a & b:" + (a+b));
        System.out.println("Difference of a & b:" + (a-b));
        System.out.println("Product of a & b:" + (a*b));
        System.out.println("Division of a by b:" + (a/b));
        System.out.println(magic);
        System.out.println("Sum:"+ sum + " Difference:"+ diff+ " Product:"+ mult + " Quotient:"+ div);

    }
}
