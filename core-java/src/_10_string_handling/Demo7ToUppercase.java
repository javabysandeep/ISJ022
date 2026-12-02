package _10_string_handling;

public class Demo7ToUppercase {
    public static void main(String[] args) {
        String str = "java";
        str.toUpperCase();
        System.out.println(str);//java

        str = str.toUpperCase();
        System.out.println(str);//JAVA
    }
}
