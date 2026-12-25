package _14_collection_framework._03_queue_impl;

import java.util.*;

public class Demo4CustomObjectsPriorityQueueComparator {
    public static void main(String[] args) {

        class Student {

            int id;
            String name;
            String address;

            public Student(int id, String name, String address) {
                this.id = id;
                this.name = name;
                this.address = address;
            }

            @Override
            public String toString() {
                return "Student{" +
                        "id=" + id +
                        ", name='" + name + '\'' +
                        ", address='" + address + '\'' +
                        '}';
            }


        }

        Student s1 = new Student(1, "vikas", "pune");
        Student s2 = new Student(11, "ankit", "mumbai");
        Student s3 = new Student(2, "pradnya", "delhi");
        Student s4 = new Student(12, "prem", "chennai");
        Student s5 = new Student(13, "dhruv", "banglore");
        Student s6 = new Student(3, "sayali", "hyderabad");
        Student s7 = new Student(3, "sayali", "hyderabad");

        Comparator<Student> comparator1 = (o1, o2) -> o1.id - o2.id;
        Comparator<Student> comparator2 = Comparator.comparingInt(o -> o.id);
        Comparator<Student> comparator3 = (o1, o2) -> o1.name.compareTo(o2.name);

        Queue<Student> queue = new PriorityQueue<>(comparator3);
        queue.add(s1);
        queue.add(s2);
        queue.add(s3);
        queue.add(s4);
        queue.add(s5);
        queue.add(s6);
        queue.add(s7);

        System.out.println(queue.poll());
        System.out.println(queue.poll());
        System.out.println(queue.poll());
        System.out.println(queue.poll());
        System.out.println(queue.poll());
        System.out.println(queue.poll());
        System.out.println(queue.poll());

    }
}
