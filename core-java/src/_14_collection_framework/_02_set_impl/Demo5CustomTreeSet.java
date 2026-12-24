package _14_collection_framework._02_set_impl;

import java.util.Set;
import java.util.TreeSet;

public class Demo5CustomTreeSet {
    public static void main(String[] args) {

        //uniqueness checked using compareTo or compare methods
        class Student implements Comparable<Student> {
            @Override
            public int compareTo(Student o) {
                return this.id - o.id;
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
        Student s7 = new Student(3, "sayali", "hyderabad");

        Set<Student> set = new TreeSet<>();
        set.add(s1);
        set.add(s2);
        set.add(s3);
        set.add(s4);
        set.add(s5);
        set.add(s6);
        set.add(s7);

        for (Student student : set) {
            System.out.println(student);
        }

    }
}
