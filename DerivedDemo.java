import java.util.Scanner;

class Parent {
    String mstatus;
    public Parent(String mstatus) {
        this.mstatus = mstatus;
    }
}

public class DerivedDemo extends Parent {
    String name;
    String gender;

    public DerivedDemo(String mstatus, String name, String gender){
        super(mstatus);
        this.name = name;
        this.gender = gender;
    }
    public void displayCard(){
        System.out.println("Name : "+this.name);
        System.out.println("Gender : "+this.gender);
        if(this.mstatus.equals("Yes")) System.out.println("Married : Yes");
        else System.out.println("Married : No");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DerivedDemo user1, user2, user3;
        
        // for(int i=0;i<3;i++){
        //     String nn,gg,mm;
        //     System.out.print("Enter name : ");
        //     nn = sc.nextLine();
        //     System.out.print("\nEnter gender : ");
        //     gg = sc.nextLine();
        //     System.out.print("\nMarried (yes/no) : ");
        //     mm = sc.next();

        user1 = new DerivedDemo("Yes","Neha Pandey","Female");
        user2 = new DerivedDemo("Yes","Prashant Tiwari","Male");
        user3 = new DerivedDemo("No","Vicky Tiwari","Male");
        user1.displayCard();
        System.out.println();
        user2.displayCard();
        System.out.println();
        user3.displayCard();
        // }
        

    }
}