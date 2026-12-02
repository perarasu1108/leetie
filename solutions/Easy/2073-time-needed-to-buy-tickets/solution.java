// ──────────────────────────────────────────────────
// Problem  : 2073. Time Needed to Buy Tickets
// Difficulty: Easy
// Tags     : Array, Queue, Simulation
// Link     : https://leetcode.com/problems/time-needed-to-buy-tickets/
// Runtime  : 3 ms (beats 45%)
// Memory   : 42164000 (beats 97%)
// Language : java
// Copyright: (c) 2026 perarasu1108. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int timeRequiredToBuy(int[] t, int k) {
        int n=t.length;
        int ti=0;
        int i=0;
    while(t[k]!=0){
        i=i%n;
        if(t[i]==0) {
            i++;continue;}
        t[i++]--;
        ti++;
    }
    return ti;

    }
}