public class TestMethod1 {

    static void display1() {
        System.out.println("This is statis method.");
    }

    public void display2() {
        System.out.println("This is non-statis method.");
         display1();

    }

    public static void main(String[] args) {
        display1();

        TestMethod1 t = new TestMethod1();
        t.display2();

    }
    
}
