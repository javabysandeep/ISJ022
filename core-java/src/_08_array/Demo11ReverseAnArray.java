package _08_array;

import java.util.Arrays;

public class Demo11ReverseAnArray {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        //0th index =10
        //1st index = 20
        //2nd index = 30
        //3rd index = 40
        //4th index = 50
        //after reverse
        //0th index =50
        //1st index = 40
        //2nd index = 30
        //3rd index = 20
        //4th index = 10
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        System.out.println(Arrays.toString(arr));

    }
}
