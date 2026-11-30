package _08_array;

public class Demo9MinimumElement {
    public static void main(String[] args) {
        int[] array = {70, 68, 86, 87, 55, 88, -10};
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }
        System.out.println(min);
    }
}
