package com.example.problems;

import com.example.utils.StringUtil;

import java.util.HashSet;

public class Problem_547 {
    public static void main(String[] args) {
        int[][] input = StringUtil.toInt2DArray("[[1,0,0,1],[0,1,1,0],[0,1,1,1],[1,0,1,1]]");
        System.out.println(new Problem_547().findCircleNum(input));
    }
    public int findCircleNum(int[][] isConnected) {
        HashSet<Integer> visited = new HashSet<>();
        int count = 0;
        for (int i = 0; i < isConnected.length; i++) {
            if (!visited.contains(i)) {
                count++;
                dfs(isConnected, visited, isConnected[i]);
            }
        }
        return count;
    }

    private void dfs(int[][] isConnected, HashSet<Integer> visited, int[] province) {
        for (int j = 0; j < isConnected.length; j++) {
            if (visited.contains(j)) continue;
            if (province[j] == 1) {
                visited.add(j);
                dfs(isConnected, visited, isConnected[j]);
            }
        }
    }

}
