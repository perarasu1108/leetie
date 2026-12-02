-- ──────────────────────────────────────────────────
-- Problem  : 586. Customer Placing the Largest Number of Orders
-- Difficulty: Easy
-- Tags     : Database
-- Link     : https://leetcode.com/problems/customer-placing-the-largest-number-of-orders/
-- Runtime  : 516 ms (beats 62%)
-- Memory   : 0B (beats 100%)
-- Language : mysql
-- Copyright: (c) 2026 perarasu1108. All rights reserved.
-- Synced by: leetie
-- ──────────────────────────────────────────────────

# Write your MySQL query statement below
select customer_number from Orders
group by customer_number 
order by count(*) desc
limit 1;