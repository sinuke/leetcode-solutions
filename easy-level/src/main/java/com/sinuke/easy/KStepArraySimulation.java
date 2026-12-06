package com.sinuke.easy;

import java.util.Arrays;

public class KStepArraySimulation {

    public int[] simulateArray(int[] nums, int k) {
        for (int j = 0; j < k; j++) {
            int[] u = Arrays.copyOf(nums, nums.length);
            for (int i = 0; i < nums.length; i++) {
                if (i > 0 && nums[i] > nums[i - 1]) u[i]++;
                if (i < nums.length - 1 && nums[i] <= nums[i + 1]) u[i]--;
            }
            nums = u;
        }

        return nums;
    }

}
