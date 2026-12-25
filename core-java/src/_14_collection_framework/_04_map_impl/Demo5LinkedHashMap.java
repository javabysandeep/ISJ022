package _14_collection_framework._04_map_impl;

import java.util.*;

public class Demo5LinkedHashMap {
    public static void main(String[] args) {
        Map<Character, Integer> map = new LinkedHashMap<>();
        map.put('a', 1);
        map.put('b', 2);
        map.put('c', 3);
        map.put('d', 4);
        map.put('e', 5);
        map.put('e', 6);
        System.out.println(map);

        //{a=1, b=2, c=3, d=4, e=6}

    }
}
