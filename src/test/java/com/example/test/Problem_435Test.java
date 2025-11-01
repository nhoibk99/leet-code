package com.example.test;

import com.example.problems.Problem_435;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Problem_435Test extends Problem_435 {

    @Test
    void testEraseOverlapIntervals1() {
        int[][] input = new int[][]{{1,2},{2,3},{3,4},{1,3}};
        int expected = 1;
        int rs = eraseOverlapIntervals(input);

        assertEquals(expected, rs);
    }

    @Test
    void testEraseOverlapIntervals2() {
        int[][] input = new int[][]{{1,4},{1,2},{2,3},{3,4},{4,5}};
        int expected = 1;
        int rs = eraseOverlapIntervals(input);

        assertEquals(expected, rs);
    }

    @Test
    void testEraseOverlapIntervals3() {
        int[][] input = new int[][]{{1,4},{1,3},{2,3},{3,4},{4,5}};
        int expected = 2;
        int rs = eraseOverlapIntervals(input);

        assertEquals(expected, rs);
    }

    @Test
    void testEraseOverlapIntervals4() {
        int[][] input = new int[][]{{1,4},{1,3},{2,3},{3,4},{4,5}};
        int expected = 2;
        int rs = eraseOverlapIntervals(input);

        assertEquals(expected, rs);
    }

    @Test
    void testEraseOverlapIntervals5() {
        int[][] input = new int[][]{{1,4},{1,3},{2,3},{3,4},{4,5}};
        int expected = 2;
        int rs = eraseOverlapIntervals(input);

        assertEquals(expected, rs);
    }
}