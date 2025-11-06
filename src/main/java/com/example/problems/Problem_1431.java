package com.example.problems;

import java.util.ArrayList;
import java.util.List;

public class Problem_1431 {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> rs = new ArrayList<>();
        int maxCandies = 0;
        for (int i = 0; i < candies.length; i++) {
            maxCandies = Math.max(maxCandies, candies[i]);
        }
        for (int i = 0; i < candies.length; i++) {
            if (candies[i] + extraCandies >= maxCandies) {
                rs.add(true);
            } else {
                rs.add(false);
            }
        }
        return rs;
    }


}
