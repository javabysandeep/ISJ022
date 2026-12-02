package _10_string_handling;

public class Demo12StringBuffer {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Hello World!");
        //StringBuffer sb2 = "abc";//CTE
        sb.append("Hello World!");
        System.out.println(sb);

        sb.delete(0, 2);
        System.out.println(sb);

        sb.reverse();
        System.out.println(sb);
    }
}
