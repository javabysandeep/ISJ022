package _11_exception_handling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Demo3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter numbers");
        try {
            int number1 = input.nextInt();
            int number2 = input.nextInt();
            System.out.println(number1 / number2);
            String str = null;
            System.out.println(str.hashCode());
        } catch (InputMismatchException e) {
            System.out.println("Invalid input");
        } catch (ArithmeticException e) {
            System.out.println("Invalid input: divide by zero");
            System.out.println("Invalid input: divide by zero");
            System.out.println("Invalid input: divide by zero");
        } catch (Exception e) {
            System.out.println("generic handler");
        }
        System.out.println("rest of the main");
    }
}
