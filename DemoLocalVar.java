public class DemoLocalVar {

    public void pupAge() {
        int age;
        age = age + 5;
        System.out.println("ME : It will be "+age+"th yr this year\n");
    }
    public static void main(String args[]) {
        DemoLocalVar dl = new DemoLocalVar();
        System.out.println("\nSid : What is age of your puppy.?");
        dl.pupAge();

    }
}