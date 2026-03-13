import java.util.Scanner;

public class javatester {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        String a, b;

        System.out.println("Enter value of a");
        a = scanner.nextLine();
        System.out.println("Enter value of b");
        b = scanner.nextLine();
        
        System.out.println("You Enter following values\na : "+a+"\nb : "+b);
    }    
}
