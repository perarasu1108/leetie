-- ──────────────────────────────────────────────────
-- Problem  : 1164. Product Price at a Given Date
-- Difficulty: Medium
-- Tags     : Database
-- Link     : https://leetcode.com/problems/product-price-at-a-given-date/
-- Runtime  : 718 ms (beats 34%)
-- Memory   : 0B (beats 100%)
-- Language : mysql
-- Copyright: (c) 2026 perarasu1108. All rights reserved.
-- Synced by: leetie
-- ──────────────────────────────────────────────────

SELECT 
    p1.product_id,
    COALESCE(p2.new_price, 10) AS price
FROM 
    (SELECT DISTINCT product_id FROM Products) p1
LEFT JOIN 
    Products p2
ON 
    p1.product_id = p2.product_id
    AND p2.change_date = (
        SELECT MAX(p3.change_date)
        FROM Products p3
        WHERE p3.product_id = p1.product_id
        AND p3.change_date <= '2019-08-16'
    );