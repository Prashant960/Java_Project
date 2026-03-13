public class LargestNumber {
    public static void main(String[] args) {
        int a= 20, b = 10, c = 5;

        if (a > b) {
            if (a > c) System.out.println("Largest number : "+a);
            else System.out.println("Largest number : "+c);
        } 
        else {
            if (b > c) System.out.println("Largest number : "+b);
            else System.out.println("Largest number : "+c);
        }
    }
}