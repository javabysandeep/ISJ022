package _14_collection_framework._04_map_impl;

import java.util.LinkedHashMap;
import java.util.Map;

public class Demo7OccurrenceOfEachCharacter {
    public static void main(String[] args) {
        String str = "good morning";
        Map<Character, Integer> map = new LinkedHashMap<>();
        for (char ch : str.toCharArray()) {
            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            } else {
                map.put(ch, 1);
            }
        }
        System.out.println(map);
    }
}
