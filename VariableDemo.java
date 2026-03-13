public class VariableDemo {
    private String name;
    private int classNo;
    private final String user;

    public VariableDemo () {
        this.name = "Neha Tiwari";
        this.classNo = 12;
        this.user = "Student";
    }
    public void displayInfo() {
        System.out.println("Name : "+this.name);
        System.out.println("Class : "+this.classNo);
        System.out.println("User Category : "+this.user);
    }


    public static void main(String[] args) {
        VariableDemo v1 = new VariableDemo();
        v1.displayInfo();
        v1.name = "Prashant Tiwari";
        v1.classNo = 12;
        // v1.user = "Professional";
        System.out.println();
        v1.displayInfo();
    }
}