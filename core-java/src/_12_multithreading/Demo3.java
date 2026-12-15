package _12_multithreading;

public class Demo3 {
    public static void main(String[] args) {
        System.out.println("task01 : print even numbers 1 to n");
        for (int i = 0; i <= 10; i = i + 2) {
            System.out.println(Thread.currentThread().getName() + " " + i);
        }
        System.out.println("task02:  print odd numbers 1 to n");
        for (int i = 1; i <= 10; i = i + 2) {
            System.out.println(Thread.currentThread().getName() + " " + i);
        }
    }
}
