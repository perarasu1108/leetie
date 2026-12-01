// ──────────────────────────────────────────────────
// Problem  : 3895. Count Digit Appearances
// Difficulty: Medium
// Tags     : Array, Math
// Link     : https://leetcode.com/problems/count-digit-appearances/
// Runtime  : 4 ms (beats 100%)
// Memory   : 46640000 (beats 38%)
// Language : java
// Copyright: (c) 2026 perarasu1108. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int countDigitOccurrences(int[] nums, int digit) {
        int ans=0;
        for(int n:nums){
            while(n>0){
                int rem=n%10;
                if(rem==digit) ans++;
                n=n/10;
            }
        }
        return ans;
    }
}