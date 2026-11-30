package _08_array;

public class Demo12JaggedArray {
    public static void main(String[] args) {
        int[][] arrayOfArray = {
                {1, 2,},
                {3, 4, 5},
                {7, 8, 9, 10}
        };
        System.out.println(arrayOfArray.length); //3
        System.out.println(arrayOfArray[0].length); //2
        System.out.println(arrayOfArray[1].length); //3
        System.out.println(arrayOfArray[2].length); //4
    }

}
