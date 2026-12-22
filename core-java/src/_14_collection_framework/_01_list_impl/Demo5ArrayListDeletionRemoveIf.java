package _14_collection_framework._01_list_impl;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Demo5ArrayListDeletionRemoveIf {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);
        System.out.println(list);

        Predicate<? super Integer> condition = input -> input % 2 == 1;

        list.removeIf(condition);

        System.out.println(list);
    }
}
