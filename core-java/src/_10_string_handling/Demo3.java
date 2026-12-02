package _10_string_handling;

public class Demo3 {
    public static void main(String[] args) {
        String s1 = new String("abc");
        String s2 = new String("abc");
        String s3 = "abc";

        //how many objects are created? ans: 3 [2 in heap and 1 in SCP]
        //       heap  scp
        //s1---> abc  abc
        //s2---> abc
        //s3--->
        System.out.println(s1.toString());//abc
        System.out.println(s2);//abc
        System.out.println(s3);//abc
    }
}
