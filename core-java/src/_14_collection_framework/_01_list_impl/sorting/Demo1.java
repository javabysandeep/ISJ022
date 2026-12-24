package _14_collection_framework._01_list_impl.sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Demo1 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(88);
        list.add(56);
        list.add(67);
        list.add(70);
        list.add(93);
        System.out.println("before sorting");
        System.out.println(list);
        Collections.sort(list);
        System.out.println("after sorting");
        System.out.println(list);
    }
}
