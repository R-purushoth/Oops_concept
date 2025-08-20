interface SingleAbstractMethod{
    public void show();
}

public class Main {
    public static void main(String[] args) {
        SingleAbstractMethod obj=new SingleAbstractMethod() {

            public void show() {
                System.out.println("Interface using Anonymous inner class");
            }
        };
        obj.show();
    }
}
