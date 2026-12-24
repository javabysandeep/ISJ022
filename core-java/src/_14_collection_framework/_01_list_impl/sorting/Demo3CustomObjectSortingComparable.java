package _14_collection_framework._01_list_impl.sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Demo3CustomObjectSortingComparable {
    public static void main(String[] args) {

        class Student implements Comparable<Student> {
            @Override
            public int compareTo(Student o) {
                // return this.id - o.id;
                return this.name.compareTo(o.name);
            }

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

        List<Student> list = new ArrayList<>();
        list.add(s1);
        list.add(s2);
        list.add(s3);
        list.add(s4);
        list.add(s5);
        list.add(s6);

        System.out.println("before sorting");
        System.out.println(list);

        Collections.sort(list);

        System.out.println("after sorting");
        System.out.println(list);
    }
}
