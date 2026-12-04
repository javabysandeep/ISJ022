package _10_string_handling;

import java.util.Arrays;

public class Demo21RemoveDuplicate {
    public static void main(String[] args) {
        String str = "hello";
        char[] array = new char[str.length()];
        int j = 0;
        for (int i = 0; i < str.length(); i++) {
            if (!isElementPresent(str.charAt(i), array)) {
                array[j++] = str.charAt(i);
            }
        }
        System.out.println(Arrays.toString(array));

    }

    private static boolean isElementPresent(char c, char[] array) {
        for (char value : array) {
            if (value == c) return true;
        }
        return false;
    }
}
