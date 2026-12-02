package _10_string_handling;

public class Demo8Replace {
    public static void main(String[] args) {
        String s = "i love java";
        s.replace("java", "python");
        System.out.println(s);//i love java

        s = s.replace("java", "python");
        System.out.println(s);//i love python
    }
}
