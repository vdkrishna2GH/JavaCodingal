public class MindRiddler {
    public static void main(String[] args) {
        int a=10;
        int b=5;
        System.out.println("++++++Guess the answer+++++");
        System.out.println("Unary operator:"+ (++a));
        System.out.println("Unary operator:"+ (b++));
        System.out.println("1+2="+ 1+2);
        System.out.println("1+2=" + (1+2));
        System.out.println(1+2+"=3");
        int increment= ++a * b++;
        System.out.println("Increment ="+increment);
        System.out.println("=============Ternary Operator=============");
        int large = (a>b)?a:b;
        System.out.println("Largest of 2 numbers:"+large);

    }
}
