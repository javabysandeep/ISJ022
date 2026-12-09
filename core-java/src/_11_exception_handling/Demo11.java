package _11_exception_handling;

public class Demo11 {
    public static void main(String[] args) {
        //System.out.println(10 / 0);
        throw new ArithmeticException("/ by zero");
    }
}
