package com.sinuke.easy;

import java.util.HashSet;
import java.util.Set;

public class FindMirrorException {

    public int findMirrorException(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) set.add(num);
        for (int num : nums) {
            int r = reverse(num);
            if (!set.contains(r)) return num;
        }
        return -1;
    }

    private int reverse(int num) {
        int r = 0;
        while (num > 0) {
            int d = num % 10;
            r = r * 10 + d;
            num /= 10;
        }
        return r;
    }

}
