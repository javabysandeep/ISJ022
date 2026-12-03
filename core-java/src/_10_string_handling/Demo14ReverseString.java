package _10_string_handling;

public class Demo14ReverseString {
    public static void main(String[] args) {
        String str = "hello";
        //output = olleh

        //wrong solution
      /*  for (int i = str.length()-1; i >=0; i--) {
            System.out.print(str.charAt(i));
        }*/

        System.out.println("solution 01 : not much optimized");
        String result = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            result += str.charAt(i);
            // ""
            //"o"
            //"ol"
            //"oll"
            //"olle"
            //"olleh"
        }
        System.out.println(result);

        System.out.println("solution 02");
        StringBuilder sb = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            sb.append(str.charAt(i));
        }
        System.out.println(sb);

        System.out.println("solution 03 : ");
        StringBuilder sb2 = new StringBuilder(str);
        sb2.reverse();
        System.out.println(sb2);

    }
}
