package com.example.problems;


import com.example.utils.StringUtil;

import java.util.HashSet;
import java.util.List;

public class Problem_841 {
    public static void main(String[] args) {
        List<List<Integer>> input = StringUtil.parseToListOfLists("[[1,3],[1,4],[2,3,4,1],[],[4,3,2]]");
        System.out.println(new Problem_841().canVisitAllRooms(input));
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        HashSet<Object> visited = new HashSet<>();
        visitRoom(rooms, visited, rooms.get(0));
        visited.add(0);
        System.out.println("visited: " + visited + " rooms: " + rooms);
        return visited.size() == rooms.size();
    }

    public void visitRoom(List<List<Integer>> rooms, HashSet<Object> visited, List<Integer> room) {
        System.out.println("visitRoom: " + room );
        for (Integer key : room) {
            if (visited.contains(key)) continue;
            visited.add(key);
            visitRoom(rooms, visited, rooms.get(key));
        }
    }

}
