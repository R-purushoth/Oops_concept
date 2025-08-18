class Student_detail{
    int roll_no;
    String name;
    public Student_detail(int roll_no, String name){  // add constructor to initialize value
        this.roll_no=roll_no;
        this.name=name;

    }
}
public class Class_object {  // main class
    public static void main(String[] args) {
        Student_detail stu1=new Student_detail(50330,"purushoth"); // object creation.
        System.out.println("Roll_no " + stu1.roll_no+" Student name " + stu1.name );
    }
}
