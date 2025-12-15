package com.lcwd.test;

import java.util.Arrays;

public class MoveZeroes {
    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 3, 12};
        int n = nums.length;
        int first_values = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] != 0) {
                int temp = nums[i];
                nums[i] = nums[first_values];
                nums[first_values] = temp;
                first_values++;

            }
        }

        // Print the array after moving zeros
        System.out.println(Arrays.toString(nums));
    }
}
