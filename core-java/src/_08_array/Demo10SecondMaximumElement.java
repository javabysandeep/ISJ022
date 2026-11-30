package _08_array;

public class Demo10SecondMaximumElement {
    public static void main(String[] args) {
        int[] array = {70, 68, 86, 87, 55, 89, -10, 88};
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        for (int i = 0; i < array.length; i++) {
            if (array[i] > max) {
                secondMax = max;
                max = array[i];
            }
            if (array[i] > secondMax && array[i] != max) {
                secondMax = array[i];
            }
        }
        System.out.println("max = " + max);
        System.out.println("secondMax = " + secondMax);
    }
}
