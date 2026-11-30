package _08_array;

public class Demo13JaggedArray {
    public static void main(String[] args) {
        int[][] arrayOfArray = {
                {1, 2,},
                {3, 4, 5},
                {7, 8, 9, 10}
        };
        System.out.println(arrayOfArray[0][0]);//1
        System.out.println(arrayOfArray[0][1]);//2

        System.out.println(arrayOfArray[1][0]);//3
        System.out.println(arrayOfArray[1][1]);//4
        System.out.println(arrayOfArray[1][2]);//5

        System.out.println(arrayOfArray[2][0]);//7
        System.out.println(arrayOfArray[2][1]);//8
        System.out.println(arrayOfArray[2][2]);//9
        System.out.println(arrayOfArray[2][3]);//10

    }

}
