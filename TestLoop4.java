public class TestLoop4 {
    public static void main(String[] args) {
        System.out.println("Student list : ");
        Student stu_list[] = { new Student("Neha",60), new Student("Prashant",61), new Student("Tanu", 62)};
        for(Student stu_name : stu_list) {
            System.out.print(stu_name);
            System.out.println();
        }
    }
}

class Student {
    String name;
    int r_no;

    public Student(String nn , int rr) {
        this.name = nn;
        this.r_no = rr;
    }

    // @Overrideladjfla
    public String toString() {
        return "[ "+this.r_no+" , "+this.name+" ]";
    }
}