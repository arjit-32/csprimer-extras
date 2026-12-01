-- Window function demo (MySQL 8.0+). Run class00_sample_data/schema.sql first.
USE notes_shop;

-- Aggregate WITHOUT collapsing rows
SELECT name, dept, salary,
       AVG(salary) OVER (PARTITION BY dept) AS dept_avg
FROM employees ORDER BY id;
-- Root Exec 200 200 | Ann Eng 120 106.6667 | Bob Eng 100 106.6667 | Cy Eng 100 106.6667
-- Di Sales 90 85 | Ed Sales 80 85

-- Ranking: ties behave differently (Bob and Cy both earn 100)
SELECT name, salary,
       ROW_NUMBER() OVER w AS row_num,   -- always unique
       RANK()       OVER w AS rnk,       -- ties share a rank, gap after
       DENSE_RANK() OVER w AS dense      -- ties share a rank, no gap
FROM employees
WINDOW w AS (PARTITION BY dept ORDER BY salary DESC)
ORDER BY dept, salary DESC, name;
-- (name salary row_num rnk dense) Ann 120 1 1 1 | Bob 100 2 2 2 | Cy 100 3 2 2
-- Root 200 1 1 1 | Di 90 1 1 1 | Ed 80 2 2 2
-- Bob/Cy get row_num 2/3 in arbitrary order; rank is 2 for both either way.

-- Top earner per dept: window functions are NOT allowed in WHERE -> wrap
SELECT name, dept, salary FROM (
  SELECT name, dept, salary,
         ROW_NUMBER() OVER (PARTITION BY dept ORDER BY salary DESC, id) AS rn
  FROM employees
) t WHERE rn = 1;
-- Root | Ann | Di

-- LAG/LEAD and running total (ORDER BY gives a running frame)
SELECT id, total,
       LAG(total) OVER (ORDER BY id)  AS prev_total,
       SUM(total) OVER (ORDER BY id)  AS running
FROM orders;
-- 1: 90 NULL 90 | 2: 20 90 110 | 3: 200 20 310 | ... | 6: 5 40 405
