-- ──────────────────────────────────────────────────
-- Problem  : 1280. Students and Examinations
-- Difficulty: Easy
-- Tags     : Database
-- Link     : https://leetcode.com/problems/students-and-examinations/
-- Runtime  : 1018 ms (beats 70%)
-- Memory   : 0B (beats 100%)
-- Language : mysql
-- Copyright: (c) 2026 perarasu1108. All rights reserved.
-- Synced by: leetie
-- ──────────────────────────────────────────────────

# Write your MySQL query statement below
select st.student_id,st.student_name,sb.subject_name,count(e.student_id) as attended_exams 
from students st cross join subjects sb left join examinations e on st.student_id=e.student_id and sb.subject_name
=e.subject_name
group by st.student_id,st.student_name,sb.subject_name
order by st.student_id,st.student_name,sb.subject_name;
