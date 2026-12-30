// ──────────────────────────────────────────────────
// Problem  : 525. Contiguous Array
// Difficulty: Medium
// Tags     : Array, Hash Table, Prefix Sum
// Link     : https://leetcode.com/problems/contiguous-array/
// Runtime  : 24 ms (beats 76%)
// Memory   : 64756000 (beats 82%)
// Language : java
// Copyright: (c) 2026 perarasu1108. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

import java.util.HashMap;

class Solution {
    public int findMaxLength(int[] nums) {
        int maxLength = 0;
        int count = 0;
        HashMap<Integer,Integer> countMap=new HashMap<>();
        countMap.put(0, -1);
        for (int i = 0; i < nums.length;i++) {
            count+=nums[i]==1?1:-1;
            if (countMap.containsKey(count)) {
                maxLength = Math.max(maxLength,i-countMap.get(count));
            } else {
                countMap.put(count,i);
            }
        }
        
        return maxLength;
    }
}