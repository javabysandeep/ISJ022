package _10_string_handling;

import java.util.Arrays;

public class Demo23MoveZeros {
    public static void main(String[] args) {
        int[] array = {1, 1, 0, 1, 0, 1, 0, 1, 0, 0};
        int zeroCount = 0;
        for (int j : array) {
            if (j == 0) zeroCount++;
        }
        for (int i = 0; i < zeroCount; i++) {
            array[i] = 0;
        }
        for (int i = zeroCount; i < array.length; i++) {
            array[i] = 1;
        }
        System.out.println(Arrays.toString(array));
    }
}
