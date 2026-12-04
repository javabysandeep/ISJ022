package _10_string_handling;

import java.util.LinkedHashSet;

public class Demo20RemoveDuplicate {
    public static void main(String[] args) {
        String str = "hello";
        StringBuilder sb = new StringBuilder();
        //output : helo
        //solution 01 : for loop inside loop
        for (int i = 0; i < str.length(); i++) {
            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j) && i != j) {

                }
            }
        }


        //solution 02 : LinkedHashSet
        LinkedHashSet<Character> set = new LinkedHashSet<>();
        for (int i = 0; i < str.length(); i++) {
            if (!set.contains(str.charAt(i))) {
                set.add(str.charAt(i));
            }
        }
        System.out.println(set);

    }
}
