package com.example.problems;

public class Problem_392 {
    public boolean isSubsequence(String s, String t) {
        int index = 0;
        for(int i = 0; i < s.length(); i++) {
            if (t.indexOf(s.charAt(i), index) == -1) return false;
            index = t.indexOf(s.charAt(i), index) + 1;
        }
        return true;
    }
}
