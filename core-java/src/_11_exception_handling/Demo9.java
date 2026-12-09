package _11_exception_handling;

public class Demo9 {
    public static void main(String[] args) {
        try {
            String str = "a";
            System.out.println(str.charAt(1));
            str = null;
            System.out.println(str.length());
        } catch (NullPointerException
                 | ArithmeticException
                 | StringIndexOutOfBoundsException e) {
            System.out.println("java 7 multi catch");
        }
    }
}
