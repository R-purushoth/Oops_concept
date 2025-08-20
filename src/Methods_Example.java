class Sample{
    String name;
    int roll_no;
    static String Department="Static Computer Application";
    public Sample(String name, int roll_no, String department){
        this.name=name;
        this.roll_no=roll_no;
    }
    public void student1(){
        System.out.println("Name "+ name+" Roll_no "+roll_no+" Department "+Department);
    }
    public void student2(){
        System.out.println("Name "+ name+" Roll_no "+roll_no+" Department "+Department);
    }
}
public class Methods_Example {
    public static void main(String[] args) {
        Sample stu1=new Sample("purushoth", 50330,"BCA");
        stu1.student1();
        Sample stu2=new Sample("Kishore",50320,"BCA");
        stu2.student2();
    }
}
