package _10_string_handling;

public class Demo10StartsEndsWith {
    public static void main(String[] args) {
        String str = "Hello World!";
        System.out.println("length: " + str.length());//12
        System.out.println(str.startsWith("Hello"));//true
        System.out.println(str.startsWith("Hi"));//false

        System.out.println(str.endsWith("!"));//true
        System.out.println(str.endsWith("?"));//false
    }
}
