package _08_array;

public class Demo15IteratingMultiDimensionalArray {
    public static void main(String[] args) {
        int[][] array = {
                {1, 2,},
                {3, 4, 5},
                {7, 8, 9, 10}
        };

        for (int[] subArray : array) {
            for (int element : subArray) {
                System.out.print(element + " ");
            }
            System.out.println();
        }
    }

}
