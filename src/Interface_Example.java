interface Interface {     //interface class
    void show();
}

abstract class Ab {               //Abstract class
    abstract void display();
}

class Student_Details extends Ab implements Interface {
    //Student_Details class extends Abstract class and Abstract class implements Interface class
    private String[] name;
    private int[] roll_no;

   public Student_Details(int size){
       name=new String[size];
       roll_no=new int[size];
   }

    public void setStudent(int index, String names, int roll_nos){
        name[index]=names;
        roll_no[index]=roll_nos;
    }

    // Implement abstract method
    void display() {
        System.out.println("Hey I am a Student in a college..");
    }

    // Implement interface method
    public void show() {
        for (int i=0;i<name.length;i++){
            System.out.println("Student Name: " + name[i] + " | Roll No: " + roll_no[i]);
        }
    }

    // Inner class
    class Inner_Class {
        static final String college = "Guru Nanak College"; // fixed
        void show() {
            System.out.println("College Name: " + college);
        }
    }
}

public class Interface_Example {
    public static void main(String[] args) {
        Student_Details studentDetails = new Student_Details(10);
        studentDetails.setStudent(0,"Abi", 50301);
        studentDetails.setStudent(1,"Alan", 50302);
        studentDetails.setStudent(2,"Bhuvi", 50303);
        studentDetails.setStudent(3,"Aarthi", 50304);
        studentDetails.setStudent(4,"purushoth", 50305);
        studentDetails.setStudent(5,"Kishore kumar", 50306);
        studentDetails.setStudent(6,"Manjunath", 50307);
        studentDetails.setStudent(7,"Raji", 50308);
        studentDetails.setStudent(8,"Ram", 50309);
        studentDetails.setStudent(9,"Vishwa", 50310);

        studentDetails.display();
        studentDetails.show();

        Student_Details.Inner_Class in = studentDetails.new Inner_Class();
        in.show();
    }
}
