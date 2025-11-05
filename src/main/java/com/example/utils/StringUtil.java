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

    public static int[][] toInt2DArray(String s) {
        // Loại bỏ các dấu [] thừa
        s = s.trim();
        if (s.startsWith("["))
            s = s.substring(1);
        if (s.endsWith("]"))
            s = s.substring(0, s.length() - 1);

        // Nếu chuỗi trống -> trả về mảng rỗng
        if (s.isEmpty()) return new int[0][0];

        // Tách từng mảng con
        String[] groups = s.split("\\],\\[");

        int[][] result = new int[groups.length][];
        for (int i = 0; i < groups.length; i++) {
            // Xoá dấu [ hoặc ] còn sót
            String row = groups[i].replaceAll("\\[|\\]", "").trim();

            if (row.isEmpty()) {
                result[i] = new int[0];
                continue;
            }

            // Tách phần tử và parse sang int
            String[] nums = row.split(",");
            result[i] = new int[nums.length];
            for (int j = 0; j < nums.length; j++) {
                result[i][j] = Integer.parseInt(nums[j].trim());
            }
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
