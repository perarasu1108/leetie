// ──────────────────────────────────────────────────
// Problem  : 881. Boats to Save People
// Difficulty: Medium
// Tags     : Array, Two Pointers, Greedy, Sorting, Timsort
// Link     : https://leetcode.com/problems/boats-to-save-people/
// Runtime  : 20 ms (beats 92%)
// Memory   : 55840000 (beats 80%)
// Language : java
// Copyright: (c) 2026 perarasu1108. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int numRescueBoats(int[] p, int l) {
        Arrays.sort(p);
        int ans=0;
        int j=p.length-1;
        int i=0;
    while(i<=j){
        if(p[i]+p[j]<=l) i++;
           
            j--;
            ans++;
        
       

      }  
      return ans; 
    }
}