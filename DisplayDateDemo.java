import java.util.Date;
public class DisplayDateDemo {
    public static void main(String args[]) {
        Date date = new Date();
        System.err.print("\nWhat is the date and time today\n:  ");
        System.out.println(date.toString());
        System.out.println();
    }
}