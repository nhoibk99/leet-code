package com.example.problems;


import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class Problem_3442 {
    public static void main(String[] args) {
        System.out.println(new Problem_3442().maxDifference("ybb"));
    }

    public int maxDifference(String s) {
        System.out.println(s);
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        System.out.println( Arrays.toString(count));
        int odd = Integer.MIN_VALUE;
        int even = Integer.MAX_VALUE;
        for (int i = 0; i < 26; i++) {
            if (count[i] % 2 == 1) {
                odd = Math.max(odd, count[i]);
            } else {
                if (count[i] != 0) {
                    even = Math.min(even, count[i]);
                }
            }
        }
        System.out.println(odd + " - " + even);
        return odd - even;
    }

    public int maxDifference2(String s) {
        System.out.println(s);
        int maxOdd = 0;
        int minEven = 0;
        int count = 0;
        for (char c : s.toCharArray()) {
            System.out.println("c: " + c);
            count = s.split(String.valueOf(c), -1).length - 1;
            if (count % 2 != 0 && count > maxOdd) {
                maxOdd = count;
            } else if (count % 2 == 0) {
                if (minEven == 0) {
                    minEven = count;
                } else if (count != 0 && count < minEven) {
                    minEven = count;
                }
            }
            System.out.println("maxOdd:" + maxOdd + " - minEven:" + minEven);
        }
        System.out.println("final maxOdd:" + maxOdd + " - minEven:" + minEven);
        return maxOdd - minEven;
    }

    public int maxDifference1(String s) {
        System.out.println(s);
        HashMap<Character, Integer> map = new HashMap<>();
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        AtomicInteger maxOdd = new AtomicInteger();
        AtomicInteger minEven = new AtomicInteger();
        System.out.println(map);

        map.forEach((k, v) -> {
            if (v % 2 == 0) {
                if (minEven.get() == 0) {
                    minEven.set(v);
                } else if (v < minEven.get()) {
                    minEven.set(v);
                }
            } else if (v % 2 != 0) {
                if (v > maxOdd.get()) {
                    maxOdd.set(v);
                }
            }
        });
        return maxOdd.get() - minEven.get();
    }

}
