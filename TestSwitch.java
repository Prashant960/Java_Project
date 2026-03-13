public class TestSwitch {
    public static void main(String[] args) {
        System.out.println("You entered");
        int a = 3;
        switch(a){
            case 1 : System.out.println("First");
                    break;
            case 2 : System.out.println("Second");
                    break;
            case 3 : System.err.println("Third");
                    break;
            default : System.out.println("not listed");
                    // break;
        }
    }
}