package _11_exception_handling;

public class Demo10 {
    public static void main(String[] args) {
        try {
            m1();
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void m1() throws ArithmeticException {
        System.out.println(10 / 0);
    }
}
