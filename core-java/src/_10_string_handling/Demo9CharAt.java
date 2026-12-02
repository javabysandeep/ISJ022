package _10_string_handling;

public class Demo9CharAt {
    public static void main(String[] args) {
        String str = "good morning";
        System.out.println(str.charAt(0));//g
        System.out.println(str.charAt(1));//o

        for (int i = 0; i < str.length(); i++) {
            System.out.print(str.charAt(i));
        }

        System.out.println();
        System.out.println(str.substring(0,4));//good

    }
}
