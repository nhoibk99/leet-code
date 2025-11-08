package com.example.problems;

import java.util.Arrays;

public class Problem_283 {
    public static void main(String[] args) {
        int[] nums = new int[]{0,1,0,3,12};
        new Problem_283().moveZeroes(nums);
    }

    public void moveZeroes(int[] nums) {
        int index = 0;
        for (int num : nums) {
            if (num != 0) {
                nums[index++] = num;
            }
        }
        while (index < nums.length) {
            nums[index++] = 0;
        }
    }
    public void moveZeroes1(int[] nums) {
        int[] rs = new int[nums.length];
        int i = 0;
        int j = nums.length - 1;
        for(int index = 0; index < nums.length; index++){
            System.out.println("i: " + i + ", j: " + j + ", nums[i]: " + nums[index]);
            if (i <= j) {
                if (nums[index] == 0) {
                    rs[j] = 0;
                    j--;
                    continue;
                }
                rs[i] = nums[index];
                i++;
            }
        }
        System.out.println(Arrays.toString(rs));
        for (int k = 0; k < nums.length; k++) {
            nums[k] = rs[k];
        }
    }
}
