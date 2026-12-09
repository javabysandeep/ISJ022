package _11_exception_handling;

public class Demo1 {
    public static void main(String[] args) {
        System.out.println(10 / 0);
        System.out.println("rest of the main");
    }
}

/*

Exception in thread "main" java.lang.ArithmeticException: / by zero
	at _11_exception_handling.Demo1.main(Demo1.java:5)


*/