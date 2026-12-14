package com.sinuke.easy;

public class LongestSubsequenceWithPrimeDifferencesI {

    public int longestGoodSubsequence(int[] nums) {
        return nums.length % 2 == 0 ? nums.length / 2 : nums.length / 2 + 1;
    }

}
