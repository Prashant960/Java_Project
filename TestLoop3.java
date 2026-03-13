public class TestLoop3 {
    public static void main(String[] args) {
        System.out.println("Printing table till 2 to 5");
        for(int i=1; i<=10;i++) {
            for (int j=2; j<=20; j+=2) {
                System.out.print((i*j)+"\t");
            }
            System.out.println();
        }
    }
}
