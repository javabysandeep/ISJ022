package _08_array;

public class Demo8MaximumElement {
    public static void main(String[] args) {
        int[] array = {70, 68, 86, 87, 55, 88, -10};
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        System.out.println(max);
    }
}
