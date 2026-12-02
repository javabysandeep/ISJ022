package _10_string_handling;

public class Demo6Concat {
    public static void main(String[] args) {
        String a = "hello";
        String b = " world";
        String c = a.concat(b);
        System.out.println(a);//hello
        System.out.println(b);// world
        System.out.println(c);//hello world

        String s1 = "abc";
        s1.concat("xyz");
        System.out.println(s1);//abc

        s1 = s1.concat("xyz");
        System.out.println(s1);//abcxyz
    }
}
