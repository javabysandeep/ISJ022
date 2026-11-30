package _08_array;

public class Demo2 {
    public static void main(String[] args) {
        int[] array = {10, 20, 30, 40, 50};
        System.out.println(array[0]);//10
        System.out.println(array[1]);//20
        System.out.println(array[2]);//30
        System.out.println(array[3]);//40
        System.out.println(array[4]);//50
        //System.out.println(array[5]);//ArrayIndexOutofBoundsException

        System.out.println("Iterating the array elements");
        for (int index = 0; index < array.length; index++) {
            System.out.println(array[index]);
        }

    }
}
