package _12_multithreading;

public class Demo5 {
    public static void main(String[] args) {
        Thread even = new Thread(() -> {
            for (int i = 0; i <= 10; i = i + 2) {
                System.out.println(Thread.currentThread().getName() + " " + i);
            }
        }, "even");
        Thread odd = new Thread(() -> {
            for (int i = 0; i <= 10; i = i + 2) {
                System.out.println(Thread.currentThread().getName() + " " + i);
            }
        }, "odd");
        even.setPriority(Thread.MAX_PRIORITY);
        even.start();
        odd.start();
        System.out.println("rest of the main");
    }
}
