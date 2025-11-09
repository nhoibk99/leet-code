package com.example.problems;

public class Problem_11_Undone {
    public int maxArea(int[] height) {
        int rs = Integer.MIN_VALUE;
        for (int i = 0; i < height.length - 1; i++) {
            for (int j = i + 1; j < height.length; j++) {
                int area = (j - i) * Math.min(height[i], height[j]);
                rs = Math.max(rs, area);
            }
        }
        return rs;
    }
}
