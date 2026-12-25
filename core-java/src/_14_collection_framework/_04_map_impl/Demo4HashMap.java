package _14_collection_framework._04_map_impl;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Demo4HashMap {
    public static void main(String[] args) {
        Map<Character, Integer> map = new HashMap<>();
        map.put('a', 1);
        map.put('b', 2);
        map.put('c', 3);
        map.put('d', 4);
        map.put('e', 5);

        //get(key)
        System.out.println(map.get('a'));//1
        System.out.println(map.get('b'));//2
        System.out.println(map.get('c'));//3
        System.out.println(map.get('d'));//4
        System.out.println(map.get('e'));//5

        //getAll Keys : keySet
        Set<Character> characters = map.keySet();
        System.out.println(characters); //[a, b, c, d, e]


        //getAllValues : values
        Collection<Integer> values = map.values();
        System.out.println(values); //[1, 2, 3, 4, 5]

        //get all entries : entrySet
        Set<Map.Entry<Character, Integer>> entries = map.entrySet(); // 5 entries
        System.out.println(entries); //[a=1, b=2, c=3, d=4, e=5]

        //size()
        System.out.println("map size = " + map.size());

        //search key
        System.out.println("is key there "+map.containsKey('a')); //true

        //search value
        System.out.println("is value there "+map.containsValue(5)); //true
    }
}
