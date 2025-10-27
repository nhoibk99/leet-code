package com.example.problems;

import com.example.structure.TreeNode;

public class Problem_111 {
    public int minDepth(TreeNode root) {
        if(root == null) return 0;
        int leftHeight = getMinHeight(root.left);
        int rightHeight = getMinHeight(root.right);
        return leftHeight < rightHeight ? leftHeight + 1 : rightHeight + 1;
    }

    public int getMinHeight(TreeNode root) {
        if (root == null) { return 0;}
        if (root.left == null && root.right == null) { return 1;}
        if (root.left == null) { return getMinHeight(root.right) + 1;}
        if (root.right == null) { return getMinHeight(root.left) + 1;}
        int leftHeight = getMinHeight(root.left);
        int rightHeight = getMinHeight(root.right);
        return leftHeight < rightHeight ? leftHeight + 1 : rightHeight + 1;
    }
}
