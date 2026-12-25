package _14_collection_framework._03_queue_impl;

import java.util.LinkedList;
import java.util.Queue;

public class Demo1LinkedListImpl {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();
        //insertion : add, offer
        queue.add("prem");
        queue.add("vikas");
        queue.add("ankit");
        queue.add("sayali");
        queue.add("omkar");
        queue.add("pradnya");

        //deletion
        System.out.println(queue.poll());
        System.out.println(queue.poll());
        System.out.println(queue.poll());
        System.out.println(queue.poll());
        System.out.println(queue.poll());
        System.out.println(queue.poll());
        System.out.println(queue.poll());//null
//        System.out.println(queue.remove());//NuSuchElementException

        //inspection
        System.out.println("who's next " + queue.peek());//null
        System.out.println("who's next " + queue.element());//NuSuchElementException
    }
}
