// ──────────────────────────────────────────────────
// Problem  : 53. Maximum Subarray
// Difficulty: Medium
// Tags     : Array, Divide and Conquer, Dynamic Programming
// Link     : https://leetcode.com/problems/maximum-subarray/
// Runtime  : 1 ms (beats 100%)
// Memory   : 75784000 (beats 100%)
// Language : java
// Copyright: (c) 2026 perarasu1108. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
     public int maxSubArray(int[] nums) {
        int sum = 0;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];

            max = Math.max(max, sum);

            if (sum < 0) {
                sum = 0;
            }
        }

        return max;
}
}