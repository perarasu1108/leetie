// ──────────────────────────────────────────────────
// Problem  : 724. Find Pivot Index
// Difficulty: Easy
// Tags     : Array, Prefix Sum
// Link     : https://leetcode.com/problems/find-pivot-index/
// Runtime  : 1 ms (beats 100%)
// Memory   : 46508000 (beats 92%)
// Language : java
// Copyright: (c) 2026 perarasu1108. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int pivotIndex(int[] nums) {
        int tsum=0;
        for(int n:nums){
            tsum+=n;
        }
        int lsum=0;
        for(int i=0;i<nums.length;i++){
            int rsum=tsum-nums[i]-lsum;
            if(lsum==rsum){
                return i;
            }
            lsum+=nums[i];
        }
        return -1;
    }
}