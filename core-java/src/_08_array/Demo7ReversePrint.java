package _08_array;

public class Demo7ReversePrint {
    public static void main(String[] args) {
        int[] array = {10, 20, 30, 40, 50};
        //50,40,30,20, 10
        for (int index = array.length - 1; index >= 0; index--) {
            System.out.print(array[index] + ", ");
        }
    }
}
