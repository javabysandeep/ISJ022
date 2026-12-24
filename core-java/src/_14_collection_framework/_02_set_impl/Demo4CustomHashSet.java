package _14_collection_framework._02_set_impl;

import java.util.*;

public class Demo4CustomHashSet {
    public static void main(String[] args) {

        //uniqueness checked using equals and hashCode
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

            @Override
            public boolean equals(Object object) {
                if (object == null || getClass() != object.getClass()) return false;
                Student student = (Student) object;
                return id == student.id;
            }

            @Override
            public int hashCode() {
                return Objects.hashCode(id);
            }
        }

        Student s1 = new Student(1, "vikas", "pune");
        Student s2 = new Student(11, "ankit", "mumbai");
        Student s3 = new Student(2, "pradnya", "delhi");
        Student s4 = new Student(12, "prem", "chennai");
        Student s5 = new Student(13, "dhruv", "banglore");
        Student s6 = new Student(3, "sayali", "hyderabad");
        Student s7 = new Student(3, "sayali", "hyderabad");

        Set<Student> set = new HashSet<>();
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
