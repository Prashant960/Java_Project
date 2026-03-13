public class TestConst1 {
    private int num;

    TestConst1() {
        this.num = 10;
        System.out.println("Default constructor executed");
    }

    TestConst1(int num) {
        this();
        System.out.println("Parameterised constructor executed");
        this.num = num;
    }

    public void greet(){
        int num = 20;
        System.out.println("Hi the greet menthod executed");
        System.out.println("Local variable : "+num);
        System.out.println("Instance variable : "+this.num);

    }

    public static void main(String[] args) {
        TestConst1 t1 = new TestConst1();
        t1.greet();
        TestConst1 t2 = new TestConst1(50);
        t2.greet();
    }
    
}
