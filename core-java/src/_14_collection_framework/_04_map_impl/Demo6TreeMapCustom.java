package _14_collection_framework._04_map_impl;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class Demo6TreeMapCustom {
    public static void main(String[] args) {
        class Employee {
            int id;
            String name;
            double salary;
            String department;

            public Employee(int id, String name, double salary, String department) {
                this.id = id;
                this.name = name;
                this.salary = salary;
                this.department = department;
            }

            @Override
            public String toString() {
                return "Employee{" +
                        "id=" + id +
                        ", name='" + name + '\'' +
                        ", salary=" + salary +
                        ", department='" + department + '\'' +
                        '}';
            }
        }

        Employee e1 = new Employee(1, "prem", 10000, "IT");
        Employee e2 = new Employee(2, "ankit", 13000, "IT");
        Employee e3 = new Employee(11, "vikas", 1000, "HR");
        Employee e4 = new Employee(3, "sayali", 100, "SALES");
        Employee e5 = new Employee(12, "pradnya", 1900, "IT");
        Employee e6 = new Employee(14, "omkar", 1010, "HR");
        Employee e7 = new Employee(9, "indal", 10220, "IT");

        Map<String, List<Employee>> map = new TreeMap<>();
        map.put("IT", List.of(e1, e2, e5, e7));
        map.put("SALES", List.of(e4));
        map.put("HR", List.of(e3, e6));

        Set<Map.Entry<String, List<Employee>>> entries = map.entrySet();

        entries.forEach(entry -> {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        });

    }
}
