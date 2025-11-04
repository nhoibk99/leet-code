package com.example.utils;

import java.util.*;

public class StringUtil {
    public static List<Integer> parseToList(String input) {
        List<Integer> result = new ArrayList<>();

        if (input == null || input.isEmpty()) return result;

        input = input.trim();
        if (input.startsWith("[") && input.endsWith("]")) {
            input = input.substring(1, input.length() - 1);
        }

        if (input.isEmpty()) return result;

        for (String num : input.split(",")) {
            result.add(Integer.parseInt(num.trim()));
        }

        return result;
    }

    public static List<List<Integer>> parseToListOfLists(String input) {
        List<List<Integer>> result = new ArrayList<>();

        // Xóa dấu [ ] ngoài cùng nếu có
        input = input.trim();
        if (input.startsWith("[") && input.endsWith("]")) {
            input = input.substring(1, input.length() - 1);
        }

        // Tách các nhóm bên trong
        // Sử dụng split theo regex: "(?<=])," nghĩa là tách sau dấu "]" và dấu ","
        String[] groups = input.split("(?<=]),");

        for (String group : groups) {
            group = group.trim();
            // Xóa dấu [ ] của từng nhóm
            if (group.startsWith("[") && group.endsWith("]")) {
                group = group.substring(1, group.length() - 1);
            }

            // Nếu nhóm rỗng thì thêm danh sách rỗng
            if (group.isEmpty()) {
                result.add(new ArrayList<>());
                continue;
            }

            // Chuyển từng số sang Integer
            List<Integer> subList = new ArrayList<>();
            for (String num : group.split(",")) {
                subList.add(Integer.parseInt(num.trim()));
            }
            result.add(subList);
        }

        return result;
    }

    // Demo
    public static void main(String[] args) {
        String s = "[[1,3],[1,4],[2,3,4,1],[],[4,3,2]]";
        List<List<Integer>> list = parseToListOfLists(s);
        System.out.println(list);
    }
}
