package _10_string_handling;

public class Demo9Trim {
    public static void main(String[] args) {
        String str = "       good morning      ";
        str.trim();
        System.out.println(str);//       good morning


        str = str.trim();
        System.out.println(str);//good morning
    }
}
