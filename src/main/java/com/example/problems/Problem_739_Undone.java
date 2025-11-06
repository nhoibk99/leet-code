package com.example.problems;

public class Problem_739_Undone {
    public static void main(String[] args) {

    }

    public int[] dailyTemperatures(int[] temperatures) {
        int[] rs = new int[temperatures.length];
        for (int i = 0; i < temperatures.length; i++) {
            int temp = temperatures[i];
            for (int j = i + 1; j < temperatures.length; j++) {
                if (temp < temperatures[j]) {
                    rs[i] = j - i;
                    break;
                }
            }
        }
        return rs;
    }
}
