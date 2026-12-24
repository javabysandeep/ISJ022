package _14_collection_framework._02_set_impl;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Demo2LinkedHashSet {
    public static void main(String[] args) {
        //LinkedHashSet : unique, same or diff, insertion order, equals and hashcode, hashmap
        Set set = new LinkedHashSet();
        set.add("a");
        set.add("b");
        set.add("c");
        set.add("c");
        set.add(null);
        set.add(null);
        set.add(1);
        set.add(1);
        System.out.println(set);
        //[a, b, c, null, 1]
    }
}
