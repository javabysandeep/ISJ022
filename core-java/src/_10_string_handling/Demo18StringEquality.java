package _10_string_handling;

public class Demo18StringEquality {
    public static void main(String[] args) {
        String s1 = new String("hi");
        String s2 = new String("hello");

        System.out.println("== does the reference check");
        System.out.println(s1 == s2);//false

        System.out.println("content check equality");
        boolean isEqual = true;
        if (
                s1 == null || s2 == null
                        || s1.length() != s2.length()
        ) {
            isEqual = false;
        }
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                isEqual = false;
                break;
            }
        }
        System.out.println(isEqual ? "strings are equal" : "not equal");

    }
}
