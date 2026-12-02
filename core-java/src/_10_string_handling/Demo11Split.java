package _10_string_handling;

public class Demo11Split {
    public static void main(String[] args) {
        String str = "vikas,ankit,dhruv,prem,sayali";

        String[] split = str.split(",");

        for (String s : split) {
            System.out.println(s);
        }
    }
}
