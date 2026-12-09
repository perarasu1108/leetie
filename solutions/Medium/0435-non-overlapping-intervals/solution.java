// ──────────────────────────────────────────────────
// Problem  : 435. Non-overlapping Intervals
// Difficulty: Medium
// Tags     : Array, Dynamic Programming, Greedy, Sorting
// Link     : https://leetcode.com/problems/non-overlapping-intervals/
// Runtime  : 54 ms (beats 15%)
// Memory   : 115256000 (beats 59%)
// Language : java
// Copyright: (c) 2026 perarasu1108. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int eraseOverlapIntervals(int[][] in) {
        Arrays.sort(in,(a,b)-> Integer.compare(a[1],b[1]));
        int count=0;
        int end=in[0][1];
        for(int i=1;i<in.length;i++){
            if(in[i][0]<end) count++;
            else end=in[i][1];
        }
        return count;
    }
}