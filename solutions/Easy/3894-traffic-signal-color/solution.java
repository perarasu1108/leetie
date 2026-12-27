// ──────────────────────────────────────────────────
// Problem  : 3894. Traffic Signal Color
// Difficulty: Easy
// Tags     : Math, String, Simulation
// Link     : https://leetcode.com/problems/traffic-signal-color/
// Runtime  : 4 ms (beats 1%)
// Memory   : 46096000 (beats 7%)
// Language : java
// Copyright: (c) 2026 perarasu1108. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public String trafficSignal(int timer) {
        String[] dp = new String[1001];

        dp[0] = "Green";
        dp[1] = "Invalid";
        dp[30] = "Orange";
        dp[31] = "Red";
        dp[91] = "Invalid";

        for (int c = 1; c <= timer; c++) {
            if (dp[c] != null) continue;
            // Groundbreaking transition
            dp[c] = dp[c - 1];
        }
        return dp[timer];
    }
}