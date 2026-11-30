package _08_array;

public class Demo1 {
    public static void main(String[] args) {
        int[] array = {10, 20, 30, 40, 50};
        //array is a reference variable
        //length is an instance variable which is created inside an array object
        System.out.println(array.length); //5

        System.out.println(array);//[I@27716f4 reference value. not the array content

        int[] array1 = new int[5];
        System.out.println(array1.length); //5
    }
}
