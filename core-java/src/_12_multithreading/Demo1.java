package _12_multithreading;

public class Demo1 {
    public static void main(String[] args) {
        // creating subclass of a functional interface
        /*
            @FunctionalInterface
            public interface Runnable {

                void run();
            }
        */
        // there are different ways to create subclasses of a functional interface
        //01. traditional way
        //02. anonymous class
        //03. lambda expression
        //04. method reference
        class Worker implements Runnable {
            @Override
            public void run() {
                System.out.println("run method logic 01");
            }
        }
        Runnable r1 = new Worker();

        Runnable r2 = new Runnable() {
            @Override
            public void run() {
                System.out.println("run method logic 03");
            }
        };

        Runnable r3 = () -> System.out.println("run method logic 03");
        Runnable r4 = Demo1::display;
    }

    public static void display() {
        System.out.println("display method logic 04");
    }
}
