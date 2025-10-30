package com.example.problems;

public class Problem_1071 {
    public String gcdOfStrings(String str1, String str2) {
        if(!((str1 + str2).equals(str2 + str1))) return "";
        int gcd = gcd(str1.length(), str2.length());
        return str1.substring(0, gcd);
    }

    public int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    public String gcdOfStrings1(String str1, String str2) {
        if (str1.equals(str2)) return str1;
        int len = Math.min(str1.length(), str2.length());
        for (int i = len; i > 0; i--) {
            String divisor = str1.substring(0, i);
            if (isDivisor(divisor, str2) && isDivisor(divisor, str1)) {
                return divisor;
            }
        }
        return "";
    }

    public boolean isDivisor1(String divisor, String source) {
        while (!source.isEmpty()) {
            if (!source.startsWith(divisor)) {
                return false;
            }
            source = source.substring(divisor.length());
        }
        return true;
    }
    public boolean isDivisor(String divisor, String source) {
        return source.replace(divisor, "").isBlank();
    }
}
