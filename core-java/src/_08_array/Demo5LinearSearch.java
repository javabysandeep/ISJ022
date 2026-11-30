package _08_array;

public class Demo5LinearSearch {
    public static void main(String[] args) {
        int[] array = {10, 20, 30, 40, 50, 99, 60, 58, 33};
        int key = 99;
        boolean found = false;
        for (int temp : array) {
            if (temp == key) {
                found = true;
                break;
            }
        }
        System.out.println(found ? "found" : "not found");
    }
}
