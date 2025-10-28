package com.example.problems;

import java.util.ArrayList;
import java.util.List;

public class Problem_151 {

    public String reverseWords(String s) {
        StringBuilder rs = new StringBuilder();
        String[] list = s.split(" ");
        for (int i = list.length - 1; i >= 0; i--) {
            if(list[i].isBlank()) {
                continue;
            }
            rs.append(list[i]).append(" ");
        }
        return rs.toString().trim().replace("  ", " ");
    }
}