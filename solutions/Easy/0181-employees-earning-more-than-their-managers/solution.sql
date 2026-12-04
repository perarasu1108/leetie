-- ──────────────────────────────────────────────────
-- Problem  : 181. Employees Earning More Than Their Managers
-- Difficulty: Easy
-- Tags     : Database
-- Link     : https://leetcode.com/problems/employees-earning-more-than-their-managers/
-- Runtime  : 307 ms (beats 98%)
-- Memory   : 0B (beats 100%)
-- Language : mysql
-- Copyright: (c) 2026 perarasu1108. All rights reserved.
-- Synced by: leetie
-- ──────────────────────────────────────────────────

# Write your MySQL query statement below
SELECT e1.name as Employee
FROM Employee e1
JOIN Employee e2 ON e1.managerId = e2.id
WHERE e1.salary > e2.salary 