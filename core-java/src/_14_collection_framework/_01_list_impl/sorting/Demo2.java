package _14_collection_framework._01_list_impl.sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Demo2 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("vikas");
        list.add("ankit");
        list.add("pradnya");
        list.add("prem");
        list.add("sayali");
        list.add("dhruv");

        System.out.println("before sorting");
        System.out.println(list);
        Collections.sort(list);
        System.out.println("after sorting");
        System.out.println(list);
    }
}
