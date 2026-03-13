public class Department {
    private static int salary;
    private static String department;

    public void display() {
        System.out.println(department+" Salary : "+salary);
    }
    public static void main(String args[]) {
        salary = 10000;
        department = "HR";
        Department d1 = new Department();
        d1.display();
    }

}