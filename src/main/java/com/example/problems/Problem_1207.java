package com.example.problems;

import com.example.structure.TreeNode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class Problem_1207 {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
        HashSet<Integer> set = new HashSet<>();
        for (int e : map.values()) {
            if (set.contains(e)) return false;
            set.add(e);
        }
        return true;
    }

    public boolean uniqueOccurrences1(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
        return map.size() == new HashSet<>(Arrays.asList(map.values().toArray())).size();
    }

}
