package com.numbers;

import java.util.HashMap;

public class FirstNonRepeat {
    public static void main(String[] args) {
        String str = "swiss";
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        for (int j = 0; j < str.length(); j++) {
            char c = str.charAt(j);
            if (map.get(c) == 1) {
 System.out.println("First non-repeating character: " + c);
                return;
            }
        }
 System.out.println("No non-repeating character found");
    }
}