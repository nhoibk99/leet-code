package com.example.problems;

import com.example.structure.TreeNode;

public class Problem_110 {
    public boolean isBalanced(TreeNode root) {
        if(root == null) return true;
        int leftHeight = getHeight(root.left);
        int rightHeight = getHeight(root.right);
        return (leftHeight - rightHeight) <= 1 && (leftHeight - rightHeight) >=  -1
                && isBalanced(root.left)
                && isBalanced(root.right);
    }

    public int getHeight(TreeNode root) {
        if (root == null) { return 0;}
        if (root.left == null && root.right == null) { return 1;}
        if (root.left == null) { return getHeight(root.right) + 1;}
        if (root.right == null) { return getHeight(root.left) + 1;}
        int leftHeight = getHeight(root.left);
        int rightHeight = getHeight(root.right);
        return leftHeight > rightHeight ? leftHeight + 1 : rightHeight + 1;
    }
}
