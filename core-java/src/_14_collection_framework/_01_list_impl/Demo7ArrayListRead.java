package _14_collection_framework._01_list_impl;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Demo7ArrayListRead {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);
        System.out.println("read elements one by one");

        System.out.println(list.get(0));
        System.out.println(list.get(1));
        System.out.println(list.get(2));
        System.out.println(list.get(3));
        System.out.println(list.get(4));
        System.out.println(list.get(5));
        System.out.println(list.get(6));

        System.out.println("reading using traditional for loop");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        System.out.println("reading using enhanced for loop");
        for (int temp : list) {
            System.out.println(temp);
        }

        System.out.println("reading using forEach method of java 8");
        Consumer<? super Integer> consumer1 = x -> System.out.println(x);
        Consumer<? super Integer> consumer = System.out::println;
        list.forEach(consumer);
        list.forEach(System.out::println);
    }
}
