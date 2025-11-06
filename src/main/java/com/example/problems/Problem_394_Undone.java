package com.example.problems;

import java.util.Stack;

public class Problem_394_Undone {
    public static void main(String[] args) {
        String s = "3[a]2[bc]";
        String s2 = "3[a2[c]]";
        String s3 = "100[leetcode]";
        String s4 = "3[z]2[2[y]pq4[2[jk]e1[f]]]ef";
        System.out.println(new Problem_394_Undone().decodeString(s));
    }

    public String decodeString(String s) {
        Stack<Integer> countStack = new Stack<>();
        Stack<StringBuilder> stringStack = new Stack<>();
        StringBuilder rs = new StringBuilder();
        StringBuilder currentString = new StringBuilder();
        for (char c : s.toCharArray()) {
            System.out.println("With c: " + c);
            System.out.println("countStack: " + countStack + " - stringStack: " + stringStack);
            if (Character.isDigit(c)) {
                countStack.push(c - '0');
            } else if ("[".equals(String.valueOf(c))) {
                currentString = new StringBuilder();
                stringStack.push(currentString);
            } else if ("]".equals(String.valueOf(c))) {
                currentString.append(stringStack.pop().toString().repeat(countStack.pop()));
            } else {
                stringStack.push(stringStack.pop().append(c));
            }
        }
        return currentString.toString();
    }

    public String decodeString1(String s) {
        if (s.isBlank()) return "";
        StringBuilder rs = new StringBuilder();
        for (String str : s.split("]")) {
            System.out.println("==========build first round str: " + str);
            rs.append(buildString(str));
            System.out.println("========== result build first round str: " + rs);
        }
        return rs.toString();
    }

    public boolean isNotHaveSubString(String s) {
        return s.split("\\[").length == 1;
    }

    public StringBuilder buildString(String s) {
        System.out.println("buildString: " + s);
        if (isNotHaveSubString(s)) {
            return new StringBuilder(s);
        }
        StringBuilder rs = new StringBuilder();
        String fisrtString = s.substring(0, s.indexOf("["));
        int num = 0;
        for (int i = 0; i < fisrtString.length(); i++) {
            if (Character.isDigit(fisrtString.charAt(i))) {
                rs.append(fisrtString, 0, i);
                num = Integer.parseInt(fisrtString.substring(i));
                System.out.println("fisrtString: " + fisrtString.substring(0, i));
                break;
            }
        }
        String strRemaining = s.substring(s.indexOf("[") + 1);
        System.out.println("num: " + num + " - strRemaining: " + strRemaining);
        rs.append(buildString(strRemaining).toString().repeat(num));
        return rs;
    }

}
