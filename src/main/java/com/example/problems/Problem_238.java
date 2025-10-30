package com.example.problems;

import com.example.structure.TreeNode;

public class Problem_238 {
    public int[] productExceptSelf(int[] nums) {
        int[] rs = new int[nums.length];
        int product = 1;
        int isHasZero = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                isHasZero += 1;
                continue;
            }
            product *= nums[i];
        }
        for (int i = 0; i < nums.length; i++) {
            switch (isHasZero){
                case 0:
                    rs[i] = product / nums[i];
                    break;
                case 1:
                    if (nums[i] == 0) {
                        rs[i] = product;
                        continue;
                    } else {
                        rs[i] = 0;
                    }
                    break;
                default:
                    rs[i] = 0;
                    break;
            }
        }
        return rs;
    }
}
