package _12_multithreading;

public class Demo2 {
    public static void main(String[] args) {
        //creating thread using Runnable interface
        class Worker implements Runnable {
            @Override
            public void run() {
                System.out.println("work to be done by thread");
            }
        }
        Runnable task = new Worker();
        Thread thread = new Thread(task, "t1");
        thread.setName("t1");
        thread.start();
    }
}
