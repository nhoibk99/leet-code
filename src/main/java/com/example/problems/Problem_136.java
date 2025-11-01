package com.example.problems;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Problem_136 {
    public int singleNumber(int[] nums) {
        HashMap<Integer, Integer> seen = new HashMap<>();
        for (int num : nums) {
            seen.put(num, seen.getOrDefault(num, 0) + 1);
        }
        for (int num : seen.keySet()) {
            if (seen.get(num) == 1) {
                System.gc();
                return num;
            }
        }
        return -1;
    }

    public int singleNumber1(int[] nums) {
        int rs = 0;
        for (int num : nums) {
            rs ^= num; // loại bỏ cặp giống nhau
        }
        return rs;
    }
}
