import java.lang.*;
public class demo {
    public static void main(String[] args) throws InterruptedException {
        demo.clearScr();
        System.out.println("\n\n\tHi Prashant, Kaise ho\n\n");
        Thread.sleep(2000);
        System.out.println("\n\n\tTwo seconds have passed\n\n");
        Thread.sleep(2000);

    }
    public static void clearScr() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
        // System.out.println("\f");
    }
}
