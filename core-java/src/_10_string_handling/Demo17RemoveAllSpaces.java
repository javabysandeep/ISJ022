package _10_string_handling;

public class Demo17RemoveAllSpaces {
    public static void main(String[] args) {
        String str = "   good     morning      there  ";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c != ' ') {
                sb.append(c);
            }
        }
        System.out.println(sb.toString());
    }
}
