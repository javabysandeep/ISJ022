package _12_multithreading;

public class Demo4 {
    public static void main(String[] args) {

        class Task1 implements Runnable {
            @Override
            public void run() {
//                System.out.println("task01 : print even numbers 1 to n");
                for (int i = 0; i <= 10; i = i + 2) {
                    System.out.println(Thread.currentThread().getName() + " " + i);
                }
            }
        }

        class Task2 implements Runnable {
            @Override
            public void run() {
//                System.out.println("task02 : print odd numbers 1 to n");
                for (int i = 1; i <= 10; i = i + 2) {
                    System.out.println(Thread.currentThread().getName() + " " + i);
                }
            }
        }

        Runnable task1 = new Task1();
        Runnable task2 = new Task2();


        Thread even = new Thread(task1, "even");
        Thread odd = new Thread(task2, "odd");

        even.start();
        odd.start();


        System.out.println("rest of the main");
    }
}
