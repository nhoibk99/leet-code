package com.example.problems;

import java.util.ArrayList;
import java.util.List;

public class Problem_118 {
    public static void main(String[] args) {
        System.out.println(new Problem_118().generate(2));
    }

    public List<List<Integer>> generate(int numRows) {
        if (numRows == 0) return new ArrayList<>();
        List<List<Integer>> rs = new ArrayList<>(List.of(List.of(1)));
        if (numRows == 1) return rs;
        for (int i = 2; i <= numRows; i++) {
            rs.add(this.generateNewRow(rs.get(i - 2), i));
        }
        return rs;
    }

    private List<Integer> generateNewRow(List<Integer> previousRow, int i) {
        if (i == 1) return List.of(1);
        List<Integer> newRow = new ArrayList<>();
        for (int j = 0; j < i; j++) {
            if (j == 0 || j == i - 1) {
                newRow.add(1);
            } else {
                newRow.add(previousRow.get(j - 1) + previousRow.get(j));
            }
        }
        return newRow;
    }

}
