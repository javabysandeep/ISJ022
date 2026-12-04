package _10_string_handling;

public class Demo22FirstNonRepeatCharacter {
    public static void main(String[] args) {
        String str = "loveleetcode"; //output : v
        System.out.println(firstNonRepeatingChar(str));
    }

    public static char firstNonRepeatingChar(String str) {
        for (int i = 0; i < str.length(); i++) {
            boolean isRepeating = false;
            for (int j = 0; j < str.length(); j++) {
                if (i !=j && str.charAt(i) == str.charAt(j)) {
                    isRepeating = true;
                    break;
                }
            }
            if (!isRepeating) {
                return str.charAt(i);
            }
        }
        return ' ';
    }
}
