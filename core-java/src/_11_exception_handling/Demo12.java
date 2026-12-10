package _11_exception_handling;

import java.util.Scanner;

public class Demo12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter an email");
        String email = scanner.next();

        if (!email.contains("@")) {
            throw new InvalidEmailException("Invalid email");
        }
        System.out.println("provided email :" + email);
    }
}
