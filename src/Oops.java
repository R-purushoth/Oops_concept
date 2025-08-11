class data{
    private String name;
    private int age;
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
    public void show(){
        System.out.println("Customer name: "+ this.name);
        System.out.println("Customer age: "+this.age);
        if(age>=18){
            System.out.println("give customer eligible to vote");
        }else{
            System.out.println("not eligible to vote");
        }
    }
}
class show_details extends data{
    private String gender;

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void vote(){
        System.out.println("Gender: "+this.gender);
        }
    }
public class Oops {
    public static void main(String[] args) {
        show_details obj1= new show_details();
        obj1.setName("Purushoth");
        obj1.setAge(22);
        obj1.setGender("male");
        obj1.show();
        obj1.vote();
    }
}
