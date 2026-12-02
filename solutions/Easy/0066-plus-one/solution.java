// ──────────────────────────────────────────────────
// Problem  : 66. Plus One
// Difficulty: Easy
// Tags     : Array, Math
// Link     : https://leetcode.com/problems/plus-one/
// Runtime  : 0 ms (beats 100%)
// Memory   : 42884000 (beats 69%)
// Language : java
// Copyright: (c) 2026 perarasu1108. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int[] plusOne(int[] d) {
        for(int i=d.length-1;i>=0;i--){
            if(d[i]<9){
                d[i]++;
                return d;
            }
            d[i]=0;
        }
        int[] d1=new int[d.length+1];
        d1[0]=1;
        int i=1;
        for(int n:d){
            d1[i++]=n;
        }
        return d1;
    }
}