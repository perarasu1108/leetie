// ──────────────────────────────────────────────────
// Problem  : 451. Sort Characters By Frequency
// Difficulty: Medium
// Tags     : Hash Table, String, Sorting, Heap (Priority Queue), Bucket Sort, Counting
// Link     : https://leetcode.com/problems/sort-characters-by-frequency/
// Runtime  : 14 ms (beats 68%)
// Memory   : 46428000 (beats 44%)
// Language : java
// Copyright: (c) 2026 perarasu1108. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public String frequencySort(String s) {
        Map<Character, Integer> freq = new HashMap<>();
        
        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        
       ArrayList<Character> ls=new ArrayList<>(freq.keySet());
       ls.sort((a,b)-> freq.get(b)-freq.get(a));
       StringBuilder sc=new StringBuilder();
       for(char c:ls){
            int count=freq.get(c);
            for(int i=0;i<count;i++){
                sc.append(c);
            }
       }
        
        return sc.toString();
    }
}

