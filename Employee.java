public class Employee {
    public String empName;
    private int empSal;

    public Employee(String ename) {
        empName = ename;
    }
    public void empSalary(int esal) {
        empSal = esal;
    }
    public void empDisplay() {
        System.out.println("\nEmployee Name\t: "+empName);
        System.out.println("Employee Salary\t: "+empSal);
    }
    public static void main(String args[]) {
        Employee emp1 = new Employee("Samay Raina");
        emp1.empSalary(100000);
        emp1.empDisplay();
        System.out.println();
    }
}