package com.example.problems;

public class Problem_605 {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        for (int i = 0; i < flowerbed.length; i++) {
            if (n == 0) return true;
            if (isAvailablePlace(flowerbed, i)){
                flowerbed[i] = 1;
                n -= 1;
            }
        }
        return n == 0;
    }

    private boolean isAvailablePlace(int[] flowerbed, int i) {
        if (flowerbed[i] == 1) return false;
        if (i == 0) {
            return flowerbed.length == 1 || flowerbed[i + 1] == 0;
        }
        if (i == flowerbed.length - 1) {
            return flowerbed[i - 1] == 0;
        }
        return flowerbed[i - 1] == 0 && flowerbed[i + 1] == 0;
    }
}
