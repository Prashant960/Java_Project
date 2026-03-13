import java.util.Scanner;
public class OperatorDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=0,b=0;
        System.out.println("Enter 2 numbers :");
        a = sc.nextInt();
        b = sc.nextInt();
        // int largestnum = (a != b)? ((a > b)? a : b) : a ;
        int largestnum = (a > b)? a : b;
        System.out.println("\nLargest number : "+largestnum);
        System.out.println();
        String word = "";
        Boolean result = word instanceof String;
        System.out.println(result);
    }
}