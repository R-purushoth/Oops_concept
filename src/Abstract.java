abstract  class A{
    abstract void show();
    void age(){
        System.out.println(23);
    }
}
public class Abstract {
    public static void main(String[] args) {
        A obj=new A(){
                void show(){
                    System.out.println("Name: purushoth");
                }
        };
        obj.show();
        obj.age();
    }
}
