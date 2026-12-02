// ──────────────────────────────────────────────────
// Problem  : 1394. Find Lucky Integer in an Array
// Difficulty: Easy
// Tags     : Array, Hash Table, Counting
// Link     : https://leetcode.com/problems/find-lucky-integer-in-an-array/
// Runtime  : 5 ms (beats 64%)
// Memory   : 44628000 (beats 65%)
// Language : java
// Copyright: (c) 2026 perarasu1108. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int findLucky(int[] arr) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int n:arr){
            map.put(n,map.getOrDefault(n,0)+1);
        }
        int luck=0;
        for(int n:map.keySet()){
            if(n==map.get(n)) {
                if(luck<n) luck=n;
            }
        }
        if(luck==0) return -1;
        return luck;
    }
}