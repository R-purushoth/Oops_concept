interface LambdaExpression{
    public void show(int a, int b);
}
public class InterFace_lambda_ex {
    public static void main(String[] args) {
        LambdaExpression obj=(a,b) -> {
            System.out.println("lambda Expression example");
            System.out.println(a+b);
        };
        
        obj.show(10, 23);
    }

}
