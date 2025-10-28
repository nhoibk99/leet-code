package com.example.problems;

public class Problem_1768 {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder rs = new StringBuilder();
        int maxLen = Math.max(word1.length(), word2.length());
        char[] list1 = word1.toCharArray();
        char[] list2 = word2.toCharArray();

        for (int i = 0; i < maxLen; i++) {
            if(i<list1.length) {
                rs.append(list1[i]);
            }
            if(i<list2.length) {
                rs.append(list2[i]);
            }
        }
        return rs.toString();
    }

}
