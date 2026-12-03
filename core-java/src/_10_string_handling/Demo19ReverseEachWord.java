package _10_string_handling;

public class Demo19ReverseEachWord {
    public static void main(String[] args) {
        String str = "we are live now";
        //output : ew rea evil won
        String[] words = str.split(" ");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            StringBuilder sb = new StringBuilder(word);
            sb.reverse();
            result.append(sb).append(" ");
        }
        System.out.println(result);
    }
}
