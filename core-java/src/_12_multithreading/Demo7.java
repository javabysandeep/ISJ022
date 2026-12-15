package _12_multithreading;

public class Demo7 {
    public static void main(String[] args) throws InterruptedException {
        Thread even = new Thread(() -> {
            for (int i = 0; i <= 10; i = i + 2) {
                try {
                    Thread.sleep(10000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println(Thread.currentThread().getName() + " " + i);
            }
        }, "even");
        Thread odd = new Thread(() -> {
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            for (int i = 0; i <= 10; i = i + 2) {
                System.out.println(Thread.currentThread().getName() + " " + i);
            }
        }, "odd");
        even.setPriority(Thread.MAX_PRIORITY);


        even.start();
        odd.start();

        even.join(1000);
        odd.join(1000);
        System.out.println("rest of the main");

        //main thread join even and odd thread
    }
}
