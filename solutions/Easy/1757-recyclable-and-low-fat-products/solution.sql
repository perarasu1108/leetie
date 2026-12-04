-- ──────────────────────────────────────────────────
-- Problem  : 1757. Recyclable and Low Fat Products
-- Difficulty: Easy
-- Tags     : Database
-- Link     : https://leetcode.com/problems/recyclable-and-low-fat-products/
-- Runtime  : 437 ms (beats 97%)
-- Memory   : 0B (beats 100%)
-- Language : mysql
-- Copyright: (c) 2026 perarasu1108. All rights reserved.
-- Synced by: leetie
-- ──────────────────────────────────────────────────

# Write your MySQL query statement below
select product_id from Products where low_fats='Y' and recyclable='Y';