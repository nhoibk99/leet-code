package com.example.problems;

import com.example.structure.TreeNode;

import java.util.Arrays;

public class Problem_108 {
    public static void main(String[] args) {

    }

    /**
     * Definition for a binary tree node.
     * public class TreeNode {
     * int val;
     * TreeNode left;
     * TreeNode right;
     * TreeNode() {}
     * TreeNode(int val) { this.val = val; }
     * TreeNode(int val, TreeNode left, TreeNode right) {
     * this.val = val;
     * this.left = left;
     * this.right = right;
     * }
     * }
     */
    public TreeNode sortedArrayToBST(int[] nums) {
        if (nums.length == 0) {
            return null;
        }
        int mid = nums.length / 2;
        TreeNode rs = new TreeNode(nums[mid]);
        if (nums.length > 2) {
            rs.left = sortedArrayToBST(Arrays.copyOfRange(nums, 0, mid));
            rs.right = sortedArrayToBST(Arrays.copyOfRange(nums, mid + 1, nums.length));
            return rs;
        }
        rs.left = nums.length == 2 ? new TreeNode(nums[0]) : null;
        return rs;
    }

}
