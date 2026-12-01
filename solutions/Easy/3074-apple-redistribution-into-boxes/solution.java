// ──────────────────────────────────────────────────
// Problem  : 3074. Apple Redistribution into Boxes
// Difficulty: Easy
// Tags     : Array, Greedy, Sorting
// Link     : https://leetcode.com/problems/apple-redistribution-into-boxes/
// Runtime  : 5 ms (beats 53%)
// Memory   : 44196000 (beats 39%)
// Language : java
// Copyright: (c) 2026 perarasu1108. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int minimumBoxes(int[] apple, int[] cap) {
        int total=0;
        for(int n:apple){
            total+=n;
        }
        int ans=0;
        Arrays.sort(cap);
        for(int i=cap.length-1;i>=0;i--){
            total-=cap[i];
            ans++;
            if(total<=0){
                return ans;
            }
        }
        return ans;
    }
}