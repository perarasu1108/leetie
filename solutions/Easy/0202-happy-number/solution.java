// ──────────────────────────────────────────────────
// Problem  : 202. Happy Number
// Difficulty: Easy
// Tags     : Hash Table, Math, Two Pointers, Floyd's Cycle Finding Algorithm
// Link     : https://leetcode.com/problems/happy-number/
// Runtime  : 1 ms (beats 94%)
// Memory   : 42072000 (beats 50%)
// Language : java
// Copyright: (c) 2026 perarasu1108. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public boolean isHappy(int n) {
       if(n==1 || n==7) return true;
       else if(n<10) return false;
    
            int rem=0;
            while(n>0){   
                rem+=Math.pow(n%10,2);
                n/=10;
            }
            return isHappy(rem);     
    }
}