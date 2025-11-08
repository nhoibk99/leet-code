package com.example.problems;

public class Problem_334_Undone {
    public boolean increasingTriplet(int[] nums) {
        int i = 0;
        while (i < nums.length - 3){
            if (nums[i] < nums[i + 1] && nums[i + 1] < nums[i + 2]){
                return true;
            }
            i++;
        }
        return false;
    }
}
