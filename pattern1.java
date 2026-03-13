import java.util.*;

public class pattern1 {
    public static void main(String[] args) throws InterruptedException {
        pattern1.clearScr();
        // System.out.println("Loading");
        for(int i=0; i<5;i++) {
                System.out.print("Loading ");
                Thread.sleep(1000);
            for(int j=0; j<5;j++) {
                System.err.print("* ");
                Thread.sleep(1000);
            }
            System.out.println();
            // Thread.sleep(1500);
            pattern1.clearScr();
        }
    }
    public static void clearScr() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
        // System.out.println("\f");
    }
}
