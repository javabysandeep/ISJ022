package _14_collection_framework._01_list_impl;

import java.util.ArrayList;
import java.util.List;

public class Demo1 {
    public static void main(String[] args) {
        //10,20,30,40,99
        List list = new ArrayList();
        list.add(10);
        list.add(20);
        list.add(20);
        list.add("hello");
        list.add("hi");
        list.add(null);
        list.add(null);
        System.out.println(list);
    }
}
