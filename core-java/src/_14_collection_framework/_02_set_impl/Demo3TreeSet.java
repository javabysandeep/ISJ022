package _14_collection_framework._02_set_impl;

import java.util.Set;
import java.util.TreeSet;

public class Demo3TreeSet {
    public static void main(String[] args) {
        //TreeSet : unique, same type only , sorting order, compare, comparto, treemap
        Set set = new TreeSet();
        set.add("d");
        set.add("a");
        set.add("b");
        set.add("c");
        set.add("c");
//        set.add(null);
//        set.add(null);
//        set.add(1);
//        set.add(1);
        System.out.println(set);
        //[[a, b, c, d] : unique, same type and sorted
    }
}
