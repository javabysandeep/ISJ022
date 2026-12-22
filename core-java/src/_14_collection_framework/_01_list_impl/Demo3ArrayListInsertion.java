package _14_collection_framework._01_list_impl;

import java.util.ArrayList;
import java.util.List;

public class Demo3ArrayListInsertion {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("a");
        list.add("b");
        list.add("c");
        list.add("d");
        list.add("e");
        System.out.println(list);

        List<String> list2 = new ArrayList<>();
        //adding multiple elements
        list2.addAll(list);
        list2.add("xyz");
        System.out.println(list2);

        //addFirst, addLast addSpecificIndex
        list2.addFirst("hi");
        list2.addLast("bye");
        list2.add(1,"greeting");

        System.out.println(list2);
    }
}
