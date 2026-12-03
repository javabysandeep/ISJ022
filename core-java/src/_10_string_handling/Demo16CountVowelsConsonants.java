package _10_string_handling;

public class Demo16CountVowelsConsonants {
    public static void main(String[] args) {
        String str = "hello";
        //vowels : a, e, i, o, u
        //consonants : b,c,d,f,g,h,
        int countOfVowels = 0;
        int countOfConsonants = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                countOfVowels++;
            } else {
                countOfConsonants++;
            }

        }
        System.out.println("vowels: " + countOfVowels);
        System.out.println("consonants: " + countOfConsonants);
    }
}
